import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class GrepToolTest {

    private GrepTool grepTool;

    @BeforeEach
    public void setUp() throws IOException {
        List<String> iliadText = List.of(
            "Achilles sing, O Goddess! Peleus' son;",
            "His wrath pernicious, who ten thousand woes",
            "Caused to Achaia's host, sent many a soul",
            "Illustrious into Ades premature,",
            "And Heroes gave (so stood the will of Jove)",
            "To dogs and to all ravening fowls a prey,",
            "When fierce dispute had separated once",
            "The noble Chief Achilles from the son",
            "Of Atreus, Agamemnon, King of men."
        );
        writeToFile("iliad.txt", iliadText);

        List<String> midsummerNightText = List.of(
            "I do entreat your grace to pardon me.",
            "I know not by what power I am made bold,",
            "Nor how it may concern my modesty,",
            "In such a presence here to plead my thoughts;",
            "But I beseech your grace that I may know",
            "The worst that may befall me in this case,",
            "If I refuse to wed Demetrius."
        );
        writeToFile("midsummer-night.txt", midsummerNightText);

        List<String> paradiseLostText = List.of(
            "Of Mans First Disobedience, and the Fruit",
            "Of that Forbidden Tree, whose mortal tast",
            "Brought Death into the World, and all our woe,",
            "With loss of Eden, till one greater Man",
            "Restore us, and regain the blissful Seat,",
            "Sing Heav'nly Muse, that on the secret top",
            "Of Oreb, or of Sinai, didst inspire",
            "That Shepherd, who first taught the chosen Seed"
        );
        writeToFile("paradise-lost.txt", paradiseLostText);

        grepTool = new GrepTool();
    }

    @AfterEach
    public void tearDown() throws IOException {
        deleteFile("iliad.txt");
        deleteFile("midsummer-night.txt");
        deleteFile("paradise-lost.txt");
    }

    @Test
    @DisplayName("Test grepping a single file -> One file, one match, no flags")
    public void testGreppingASingleFileOneFileOneMatchNoFlags() {
        assertThat(grepTool.grep(
                "Agamemnon",
                List.of(),
                List.of("iliad.txt")))
                .isEqualTo("Of Atreus, Agamemnon, King of men.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, one match, print line numbers flag")
    public void testGreppingASingleFileOneFileOneMatchPrintLineNumbersFlag() {
        assertThat(grepTool.grep(
                "Forbidden",
                List.of("-n"),
                List.of("paradise-lost.txt")))
                .isEqualTo("2:Of that Forbidden Tree, whose mortal tast");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, one match, case-insensitive flag")
    public void testGreppingASingleFileOneFileOneMatchCaseInsensitiveFlag() {
        assertThat(grepTool.grep(
                "FORBIDDEN",
                List.of("-i"),
                List.of("paradise-lost.txt")))
                .isEqualTo("Of that Forbidden Tree, whose mortal tast");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, one match, print file names flag")
    public void testGreppingASingleFileOneFileOneMatchPrintFileNamesFlag() {
        assertThat(grepTool.grep(
                "Forbidden",
                List.of("-l"),
                List.of("paradise-lost.txt")))
                .isEqualTo("paradise-lost.txt");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, one match, match entire lines flag")
    public void testGreppingASingleFileOneFileOneMatchMatchEntireLinesFlag() {
        assertThat(grepTool.grep(
                "With loss of Eden, till one greater Man",
                List.of("-x"),
                List.of("paradise-lost.txt")))
                .isEqualTo("With loss of Eden, till one greater Man");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, one match, multiple flags")
    public void testGreppingASingleFileOneFileOneMatchMultipleFlags() {
        assertThat(grepTool.grep(
                "OF ATREUS, Agamemnon, KIng of MEN.",
                List.of("-n", "-i", "-x"),
                List.of("iliad.txt")))
                .isEqualTo("9:Of Atreus, Agamemnon, King of men.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, several matches, no flags")
    public void testGreppingASingleFileOneFileSeveralMatchesNoFlags() {
        assertThat(grepTool.grep(
                "may",
                List.of(),
                List.of("midsummer-night.txt")))
                .isEqualTo("Nor how it may concern my modesty,\n"
                        + "But I beseech your grace that I may know\n"
                        + "The worst that may befall me in this case,");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, several matches, print line numbers flag")
    public void testGreppingASingleFileOneFileSeveralMatchesPrintLineNumbersFlag() {
        assertThat(grepTool.grep(
                "may",
                List.of("-n"),
                List.of("midsummer-night.txt")))
                .isEqualTo("3:Nor how it may concern my modesty,\n"
                        + "5:But I beseech your grace that I may know\n"
                        + "6:The worst that may befall me in this case,");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, several matches, match entire lines flag")
    public void testGreppingASingleFileOneFileSeveralMatchesMatchEntireLinesFlag() {
        assertThat(grepTool.grep(
                "may",
                List.of("-x"),
                List.of("midsummer-night.txt")))
                .isEqualTo("");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, several matches, case-insensitive flag")
    public void testGreppingASingleFileOneFileSeveralMatchesCaseInsensitiveFlag() {
        assertThat(grepTool.grep(
                "ACHILLES",
                List.of("-i"),
                List.of("iliad.txt")))
                .isEqualTo("Achilles sing, O Goddess! Peleus' son;\n"
                        + "The noble Chief Achilles from the son");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, several matches, inverted flag")
    public void testGreppingASingleFileOneFileSeveralMatchesInvertedFlag() {
        assertThat(grepTool.grep(
                "Of",
                List.of("-v"),
                List.of("paradise-lost.txt")))
                .isEqualTo("Brought Death into the World, and all our woe,\n"
                        + "With loss of Eden, till one greater Man\n"
                        + "Restore us, and regain the blissful Seat,\n"
                        + "Sing Heav'nly Muse, that on the secret top\n"
                        + "That Shepherd, who first taught the chosen Seed");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, no matches, various flags")
    public void testGreppingASingleFileOneFileNoMatchesVariousFlags() {
        assertThat(grepTool.grep(
                "Gandalf",
                List.of("-n", "-l", "-x", "-i"),
                List.of("iliad.txt")))
                .isEqualTo("");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, one match, file flag takes "
            + "precedence over line flag")
    public void testGreppingASingleFileOneFileOneMatchFileFlagTakesPrecedenceOver() {
        assertThat(grepTool.grep(
                "ten",
                List.of("-n", "-l"),
                List.of("iliad.txt")))
                .isEqualTo("iliad.txt");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping a single file -> One file, several matches, inverted and "
            + "match entire lines flags")
    public void testGreppingASingleFileOneFileSeveralMatchesInvertedAndMatchEntir() {
        assertThat(grepTool.grep(
                "Illustrious into Ades premature,",
                List.of("-x", "-v"),
                List.of("iliad.txt")))
                .isEqualTo("Achilles sing, O Goddess! Peleus' son;\n"
                        + "His wrath pernicious, who ten thousand woes\n"
                        + "Caused to Achaia's host, sent many a soul\n"
                        + "And Heroes gave (so stood the will of Jove)\n"
                        + "To dogs and to all ravening fowls a prey,\n"
                        + "When fierce dispute had separated once\n"
                        + "The noble Chief Achilles from the son\n"
                        + "Of Atreus, Agamemnon, King of men.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, one match, no flags")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesOneMatchNoFlags() {
        assertThat(grepTool.grep(
                "Agamemnon",
                List.of(),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("iliad.txt:Of Atreus, Agamemnon, King of men.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, several matches, no flags")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesSeveralMatchesNoFlag() {
        assertThat(grepTool.grep(
                "may",
                List.of(),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("midsummer-night.txt:Nor how it may concern my modesty,\n"
                        + "midsummer-night.txt:But I beseech your grace that I may know\n"
                        + "midsummer-night.txt:The worst that may befall me in this case,");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, several "
            + "matches, print line numbers flag")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesSeveralMatchesPrintL() {
        assertThat(grepTool.grep(
                "that",
                List.of("-n"),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("midsummer-night.txt:5:But I beseech your grace that I may know\n"
                        + "midsummer-night.txt:6:The worst that may befall me in this case,\n"
                        + "paradise-lost.txt:2:Of that Forbidden Tree, whose mortal tast\n"
                        + "paradise-lost.txt:6:Sing Heav'nly Muse, that on the secret top");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, one match, "
            + "print file names flag")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesOneMatchPrintFileNam() {
        assertThat(grepTool.grep(
                "who",
                List.of("-l"),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("iliad.txt\n"
                        + "paradise-lost.txt");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, several "
            + "matches, case-insensitive flag")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesSeveralMatchesCaseIn() {
        assertThat(grepTool.grep(
                "TO",
                List.of("-i"),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("iliad.txt:Caused to Achaia's host, sent many a soul\n"
                        + "iliad.txt:Illustrious into Ades premature,\n"
                        + "iliad.txt:And Heroes gave (so stood the will of Jove)\n"
                        + "iliad.txt:To dogs and to all ravening fowls a prey,\n"
                        + "midsummer-night.txt:I do entreat your grace to pardon me.\n"
                        + "midsummer-night.txt:In such a presence here to plead my thoughts;\n"
                        + "midsummer-night.txt:If I refuse to wed Demetrius.\n"
                        + "paradise-lost.txt:Brought Death into the World, and all our woe,\n"
                        + "paradise-lost.txt:Restore us, and regain the blissful Seat,\n"
                        + "paradise-lost.txt:Sing Heav'nly Muse, that on the secret top");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, several "
            + "matches, inverted flag")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesSeveralMatchesInvert() {
        assertThat(grepTool.grep(
                "a",
                List.of("-v"),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("iliad.txt:Achilles sing, O Goddess! Peleus' son;\n"
                        + "iliad.txt:The noble Chief Achilles from the son\n"
                        + "midsummer-night.txt:If I refuse to wed Demetrius.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, one match, "
            + "match entire lines flag")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesOneMatchMatchEntireL() {
        assertThat(grepTool.grep(
                "But I beseech your grace that I may know",
                List.of("-x"),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("midsummer-night.txt:But I beseech your grace that I may know");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, one match, multiple flags")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesOneMatchMultipleFlag() {
        assertThat(grepTool.grep(
                "WITH LOSS OF EDEN, TILL ONE GREATER MAN",
                List.of("-n", "-i", "-x"),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("paradise-lost.txt:4:With loss of Eden, till one greater Man");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, no matches, various flags")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesNoMatchesVariousFlag() {
        assertThat(grepTool.grep(
                "Frodo",
                List.of("-n", "-l", "-x", "-i"),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, several "
            + "matches, file flag takes precedence over line number flag")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesSeveralMatchesFileFl() {
        assertThat(grepTool.grep(
                "who",
                List.of("-n", "-l"),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("iliad.txt\n"
                        + "paradise-lost.txt");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test grepping multiples files at once -> Multiple files, several "
            + "matches, inverted and match entire lines flags")
    public void testGreppingMultiplesFilesAtOnceMultipleFilesSeveralMatchesInvert2() {
        assertThat(grepTool.grep(
                "Illustrious into Ades premature,",
                List.of("-x", "-v"),
                List.of("iliad.txt", "midsummer-night.txt", "paradise-lost.txt")))
                .isEqualTo("iliad.txt:Achilles sing, O Goddess! Peleus' son;\n"
                        + "iliad.txt:His wrath pernicious, who ten thousand woes\n"
                        + "iliad.txt:Caused to Achaia's host, sent many a soul\n"
                        + "iliad.txt:And Heroes gave (so stood the will of Jove)\n"
                        + "iliad.txt:To dogs and to all ravening fowls a prey,\n"
                        + "iliad.txt:When fierce dispute had separated once\n"
                        + "iliad.txt:The noble Chief Achilles from the son\n"
                        + "iliad.txt:Of Atreus, Agamemnon, King of men.\n"
                        + "midsummer-night.txt:I do entreat your grace to pardon me.\n"
                        + "midsummer-night.txt:I know not by what power I am made bold,\n"
                        + "midsummer-night.txt:Nor how it may concern my modesty,\n"
                        + "midsummer-night.txt:In such a presence here to plead my thoughts;\n"
                        + "midsummer-night.txt:But I beseech your grace that I may know\n"
                        + "midsummer-night.txt:The worst that may befall me in this case,\n"
                        + "midsummer-night.txt:If I refuse to wed Demetrius.\n"
                        + "paradise-lost.txt:Of Mans First Disobedience, and the Fruit\n"
                        + "paradise-lost.txt:Of that Forbidden Tree, whose mortal tast\n"
                        + "paradise-lost.txt:Brought Death into the World, and all our woe,\n"
                        + "paradise-lost.txt:With loss of Eden, till one greater Man\n"
                        + "paradise-lost.txt:Restore us, and regain the blissful Seat,\n"
                        + "paradise-lost.txt:Sing Heav'nly Muse, that on the secret top\n"
                        + "paradise-lost.txt:Of Oreb, or of Sinai, didst inspire\n"
                        + "paradise-lost.txt:That Shepherd, who first taught the chosen Seed");
    }

    private void writeToFile(String filename, List<String> contents) throws IOException {
        Path file = Paths.get(filename);
        Files.write(file, contents, StandardCharsets.UTF_8);
    }

    private void deleteFile(String filename) throws IOException {
        Files.deleteIfExists(Paths.get(filename));
    }
}
