# R58-T031 Alphametics UUID rationale

No canonical entry is excluded.

## e0c08b07-9028-4d5f-91e1-d178fead8e1a

Test name: `testThreeLetters`

Java operation: `Alphametics.generate()` assigns distinct digits through `isDigitsUsed`; `Alphametics.isSumTally()` calls `mapToNumber()` for `I`, `BB`, and `ILL`. The mapping `I=1`, `B=9`, `L=0` makes `1 + 99 == 100`, so the result is included.

## a504ee41-cb92-4ec2-9f11-c37e95ab3f25

Test name: `testUniqueValue`

Java operation: `Alphametics.generate()` prevents reusing digits with `isDigitsUsed[i]`, while `isSumTally()` requires the separately mapped `A` and `B` values to produce equal numbers. `A == B` cannot be solved under the unique-letter contract, so `solve()` throws `UnsolvablePuzzleException`.

## 4e3b81d2-be7b-4c5c-9a80-cd72bc6d465a

Test name: `testLeadingZero`

Java operation: `Alphametics.isLeadingDigitZero()` rejects mappings in which `0` belongs to the first character of `ACA`, `DD`, or `BD`. The base case cannot accept a leading-zero permutation, so `solve()` throws `UnsolvablePuzzleException`.
