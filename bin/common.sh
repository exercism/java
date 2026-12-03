#!/usr/bin/env bash
set -eo pipefail

# Determine the base branch of the PR
BASE_BRANCH=${GITHUB_BASE_REF:-main}

# Fetch full history for proper diff
git fetch origin "$BASE_BRANCH"

# Compute merge base
MERGE_BASE=$(git merge-base HEAD origin/"$BASE_BRANCH")

# Get changed files relative to merge base
changed_files=$(git diff --name-only "$MERGE_BASE" HEAD)

# Threshold of changed exercises above which the full suite is run instead of per-exercise loops
MAX_CHANGED_EXERCISES=${MAX_CHANGED_EXERCISES:-10}

# Extract unique exercise directories
get_changed_exercises() {
  echo "$changed_files" | \
    grep -E '^exercises/(practice|concept)/[^/]+/.+\.java$' | \
    cut -d/ -f1-3 | sort -u || true
}

# Variables for reuse
changed_exercises=$(get_changed_exercises)
if [ -z "$changed_exercises" ]; then
  changed_exercise_count=0
else
  changed_exercise_count=$(echo "$changed_exercises" | wc -l)
fi

# Run the full suite command if Gradle build files changed or too many exercises changed
run_full_suite_if_needed() {
  local command="$1"
  local gradle_message="$2"
  local bulk_message="$3"

  if echo "$changed_files" | grep -qE '(\.gradle|gradlew|\.bat|settings\.gradle|gradle-wrapper\.(properties|jar))$'; then
    echo "$gradle_message"
    eval "$command"
    exit $?
  fi

  if [ "$changed_exercise_count" -gt "$MAX_CHANGED_EXERCISES" ]; then
    echo "$bulk_message ($changed_exercise_count > $MAX_CHANGED_EXERCISES)"
    eval "$command"
    exit $?
  fi
}
