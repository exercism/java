#!/usr/bin/env python3

import json
import os
import shutil
import subprocess
import sys
import tempfile
import xml.etree.ElementTree as ET
from pathlib import Path

try:
    import tomllib
except ModuleNotFoundError:
    tomllib = None


REPO = Path(__file__).resolve().parents[2]
EXERCISE = REPO / "exercises/practice/alphametics"
WORK = REPO / "work/R58-T031"
CASES_FILE = WORK / "selected_cases.json"


def run(command, cwd, env=None):
    completed = subprocess.run(
        command,
        cwd=cwd,
        env=env,
        text=True,
        stdout=subprocess.PIPE,
        stderr=subprocess.STDOUT,
    )
    return completed


def find_java_home():
    candidates = [
        Path("/opt/homebrew/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home"),
        Path("/opt/homebrew/opt/openjdk/libexec/openjdk.jdk/Contents/Home"),
        Path("/usr/local/opt/openjdk@25/libexec/openjdk.jdk/Contents/Home"),
        Path("/usr/local/opt/openjdk/libexec/openjdk.jdk/Contents/Home"),
    ]
    for candidate in candidates:
        if (candidate / "bin/java").exists():
            return candidate
    java = shutil.which("java")
    if java:
        resolved = Path(java).resolve()
        if resolved.parent.name == "bin":
            return resolved.parent.parent
    return None


def scratch_test_source():
    return r"""import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static java.util.Map.entry;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class R58T031CanonicalCasesTest {
    @Test
    @DisplayName("puzzle with three letters")
    public void testThreeLetters() throws UnsolvablePuzzleException {
        assertThat(new Alphametics("I + BB == ILL").solve())
            .containsOnly(entry('I', 1), entry('B', 9), entry('L', 0));
    }

    @Test
    @DisplayName("solution must have unique value for each letter")
    public void testUniqueValue() {
        Alphametics alphametics = new Alphametics("A == B");
        assertThatExceptionOfType(UnsolvablePuzzleException.class)
            .isThrownBy(alphametics::solve);
    }

    @Test
    @DisplayName("leading zero solution is invalid")
    public void testLeadingZero() {
        Alphametics alphametics = new Alphametics("ACA + DD == BD");
        assertThatExceptionOfType(UnsolvablePuzzleException.class)
            .isThrownBy(alphametics::solve);
    }
}
"""


def assert_check(condition, message, failures):
    if not condition:
        failures.append(message)


def load_canonical_toml(path):
    if tomllib is not None:
        with path.open("rb") as handle:
            return tomllib.load(handle)

    canonical = {}
    current_uuid = None
    for raw_line in path.read_text().splitlines():
        line = raw_line.strip()
        if line.startswith("[") and line.endswith("]"):
            current_uuid = line[1:-1]
            canonical[current_uuid] = {}
        elif current_uuid and "=" in line:
            key, value = (part.strip() for part in line.split("=", 1))
            canonical[current_uuid][key] = value.strip('"')
    return canonical


def main():
    WORK.mkdir(parents=True, exist_ok=True)
    failures = []
    selected = json.loads(CASES_FILE.read_text())

    canonical = load_canonical_toml(EXERCISE / ".meta/tests.toml")

    inventory = {
        "entry_count": len(canonical),
        "entries": [
            {
                "uuid": uuid,
                "description": details["description"],
                "excluded": "include" in details and details["include"] is False,
            }
            for uuid, details in canonical.items()
        ],
    }
    (WORK / "canonical_inventory.json").write_text(
        json.dumps(inventory, indent=2) + "\n"
    )

    exclusion_count = sum(entry["excluded"] for entry in inventory["entries"])
    assert_check(inventory["entry_count"] == 10, "canonical entry count is not 10", failures)
    assert_check(exclusion_count == 0, "canonical exclusion count is not 0", failures)

    test_names = {
        "e0c08b07-9028-4d5f-91e1-d178fead8e1a": "testThreeLetters",
        "a504ee41-cb92-4ec2-9f11-c37e95ab3f25": "testUniqueValue",
        "4e3b81d2-be7b-4c5c-9a80-cd72bc6d465a": "testLeadingZero",
    }
    test_source = (EXERCISE / "src/test/java/AlphameticsTest.java").read_text()
    for uuid, name in test_names.items():
        assert_check(
            f"public void {name}(" in test_source,
            f"{uuid}: test name {name} not found",
            failures,
        )
        assert_check(
            uuid in selected,
            f"{uuid}: selected rationale missing",
            failures,
        )

    config = json.loads((EXERCISE / ".meta/config.json").read_text())
    solution_files = config["files"]["solution"]
    test_files = config["files"]["test"]
    example_files = config["files"]["example"]
    assert_check(bool(solution_files and test_files and example_files),
                  "config paths for solution/test/example are incomplete", failures)

    java_home = find_java_home()
    env = os.environ.copy()
    if java_home:
        env["JAVA_HOME"] = str(java_home)
        env["PATH"] = str(java_home / "bin") + os.pathsep + env["PATH"]

    python_version = sys.version.replace("\n", " ")
    java_result = run(["java", "-version"], REPO, env)
    java_version = java_result.stdout.splitlines()[0] if java_result.stdout else "unavailable"

    expected = {
        "canonical_entry_count": 10,
        "canonical_exclusion_count": 0,
        "selected_cases": selected,
        "gradle_return_code": 0,
        "test_counts": {"tests": 13, "failures": 0, "errors": 0, "skipped": 9},
    }
    (WORK / "expected.json").write_text(json.dumps(expected, indent=2) + "\n")

    with tempfile.TemporaryDirectory(prefix="r58-t031-") as temp_name:
        scratch = Path(temp_name) / "alphametics"
        shutil.copytree(EXERCISE, scratch, symlinks=True)

        for solution, example in zip(solution_files, example_files):
            source = EXERCISE / example
            destination = scratch / solution
            assert_check(source.is_file(), f"example source missing: {example}", failures)
            assert_check(destination.parent.is_dir(),
                         f"solution parent missing in scratch: {solution}", failures)
            shutil.copy2(source, destination)

        (scratch / "src/test/java/R58T031CanonicalCasesTest.java").write_text(
            scratch_test_source()
        )

        subprocess_result = run(["./gradlew", "test"], scratch, env)
        (WORK / "gradle.log").write_text(subprocess_result.stdout)

        test_counts = {"tests": 0, "failures": 0, "errors": 0, "skipped": 0}
        xml_root = scratch / "build/test-results/test"
        if xml_root.is_dir():
            for xml_file in xml_root.glob("TEST-*.xml"):
                root = ET.parse(xml_file).getroot()
                for key in test_counts:
                    test_counts[key] += int(root.attrib.get(key, 0))

        actual = {
            "canonical_entry_count": inventory["entry_count"],
            "canonical_exclusion_count": exclusion_count,
            "selected_cases": {
                uuid: {
                    "test_name": details["test_name"],
                    "display_name": details["display_name"],
                    "puzzle": details["puzzle"],
                    "expected": details["expected"],
                    "rationale": details["rationale"],
                }
                for uuid, details in selected.items()
            },
            "gradle_return_code": subprocess_result.returncode,
            "test_counts": test_counts,
        }
        (WORK / "actual.json").write_text(json.dumps(actual, indent=2) + "\n")

        assert_check(
            subprocess_result.returncode == 0,
            f"scratch Gradle test failed with return code {subprocess_result.returncode}",
            failures,
        )
        assert_check(test_counts == expected["test_counts"],
                     f"unexpected test counts: {test_counts}", failures)

    gradle_result = run(["./gradlew", "--version"], EXERCISE, env)
    gradle_version = next(
        (line for line in gradle_result.stdout.splitlines() if line.startswith("Gradle ")),
        "unavailable",
    )
    versions = {
        "python": python_version,
        "java": java_version,
        "gradle": gradle_version,
        "java_home": str(java_home) if java_home else "not set",
    }
    (WORK / "tool_versions.json").write_text(json.dumps(versions, indent=2) + "\n")

    (WORK / "check.log").write_text(
        "\n".join(["PASS" if not failures else "FAIL"] + failures) + "\n"
    )

    if failures:
        print("R58-T031 assertions failed:")
        for failure in failures:
            print(f"- {failure}")
        return 1

    print("R58-T031 passed:")
    print(f"- canonical entries: {inventory['entry_count']}")
    print(f"- exclusions: {exclusion_count}")
    print(f"- selected UUID tests: {len(selected)}")
    print(f"- Gradle tests: {test_counts}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
