# Maintenance Notes: `alphametics`

## Canonical Case Coverage Summary

- Total canonical entries in `exercises/practice/alphametics/.meta/tests.toml`: **10**
- Included: **10** (no `include = false` exclusions)
- Excluded: **0**

All 10 canonical cases in `.meta/tests.toml` map 1-to-1 to `@Test` methods in `exercises/practice/alphametics/src/test/java/AlphameticsTest.java`. The learner-facing stub throws `UnsupportedOperationException`, and all tests pass against `.meta/src/reference/java/Alphametics.java`.

## Selected UUID Rationales

| Canonical UUID | Canonical Description | Java Test Method (`@DisplayName`) | Status | Rationale & Java Operation |
| --- | --- | --- | --- | --- |
| `e0c08b07-9028-4d5f-91e1-d178fead8e1a` | `puzzle with three letters` | `testThreeLetters` (`"puzzle with three letters"`) | Included | Solves `I + BB == ILL`. `Alphametics.generate()` assigns distinct digits to characters via `isDigitsUsed`, and `Alphametics.isSumTally()` evaluates `mapToNumber()` to verify `1 + 99 == 100`. |
| `a504ee41-cb92-4ec2-9f11-c37e95ab3f25` | `solution must have unique value for each letter` | `testUniqueValue` (`"solution must have unique value for each letter"`) | Included | Tests puzzle `A == B`. Since each character must have a unique non-reusable digit, `A` and `B` cannot be assigned the same value. No valid assignment exists, and `solve()` correctly throws `UnsolvablePuzzleException`. |
| `4e3b81d2-be7b-4c5c-9a80-cd72bc6d465a` | `leading zero solution is invalid` | `testLeadingZero` (`"leading zero solution is invalid"`) | Included | Tests puzzle `ACA + DD == BD`. `Alphametics.isLeadingDigitZero()` verifies whether the leading letter of any word is mapped to `0`. Mappings violating this invariant are pruned, leading to `UnsolvablePuzzleException`. |

## Full Canonical UUID-to-Test Mapping

| Canonical UUID | Canonical Description | Java Test Method | Included |
| --- | --- | --- | --- |
| `e0c08b07-9028-4d5f-91e1-d178fead8e1a` | `puzzle with three letters` | `testThreeLetters` | Yes |
| `a504ee41-cb92-4ec2-9f11-c37e95ab3f25` | `solution must have unique value for each letter` | `testUniqueValue` | Yes |
| `4e3b81d2-be7b-4c5c-9a80-cd72bc6d465a` | `leading zero solution is invalid` | `testLeadingZero` | Yes |
| `8a3e3168-d1ee-4df7-94c7-b9c54845ac3a` | `puzzle with two digits final carry` | `testTwoDigitsFinalCarry` | Yes |
| `a9630645-15bd-48b6-a61e-d85c4021cc09` | `puzzle with four letters` | `testFourLetters` | Yes |
| `3d905a86-5a52-4e4e-bf80-8951535791bd` | `puzzle with six letters` | `testSixLetters` | Yes |
| `4febca56-e7b7-4789-97b9-530d09ba95f0` | `puzzle with seven letters` | `testSevenLetters` | Yes |
| `12125a75-7284-4f9a-a5fa-191471e0d44f` | `puzzle with eight letters` | `testEightLetters` | Yes |
| `fb05955f-38dc-477a-a0b6-5ef78969fffa` | `puzzle with ten letters` | `testTenLetters` | Yes |
| `9a101e81-9216-472b-b458-b513a7adacf7` | `puzzle with ten letters and 199 addends` | `testTenLettersAnd199Addends` | Yes |
