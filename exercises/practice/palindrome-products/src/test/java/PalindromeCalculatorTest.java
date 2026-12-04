import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.SortedMap;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class PalindromeCalculatorTest {

    private PalindromeCalculator palindromeCalculator;

    @BeforeEach
    public void setUp() {
        palindromeCalculator = new PalindromeCalculator();
    }

    private void checkPalindromeWithFactorsMatchesExpected(List<List<Integer>> expectedPalindromeFactors,
                                                           long expectedValueOfPalindrome,
                                                           SortedMap<Long, List<List<Integer>>> actualPalindromes,
                                                           long actualValueOfPalindrome) {
        assertThat(actualPalindromes).isNotNull();
        assertThat(actualPalindromes.isEmpty()).isFalse();

        assertThat(actualValueOfPalindrome).isEqualTo(expectedValueOfPalindrome);

        List<List<Integer>> actualPalindromeFactors = actualPalindromes.get(actualValueOfPalindrome);
        assertThat(actualPalindromeFactors).containsExactlyInAnyOrderElementsOf(expectedPalindromeFactors);
    }

    @Test
    @DisplayName("find the smallest palindrome from single digit factors")
    public void findTheSmallestPalindromeFromSingleDigitFactors() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(1, 9);

        List<List<Integer>> expected = List.of(
                List.of(1, 1)
        );
        long expectedValue = 1L;
        checkPalindromeWithFactorsMatchesExpected(expected, expectedValue, palindromes, palindromes.firstKey());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("find the largest palindrome from single digit factors")
    public void findTheLargestPalindromeFromSingleDigitFactors() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(1, 9);

        List<List<Integer>> expected = List.of(
                List.of(1, 9),
                List.of(3, 3)
        );
        long expectedValue = 9L;
        checkPalindromeWithFactorsMatchesExpected(expected, expectedValue, palindromes, palindromes.lastKey());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("find the smallest palindrome from double digit factors")
    public void findTheSmallestPalindromeFromDoubleDigitFactors() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(10, 99);

        List<List<Integer>> expected = List.of(
                List.of(11, 11)
        );
        long expectedValue = 121L;
        checkPalindromeWithFactorsMatchesExpected(expected, expectedValue, palindromes, palindromes.firstKey());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("find the largest palindrome from double digit factors")
    public void findTheLargestPalindromeFromDoubleDigitFactors() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(10, 99);

        List<List<Integer>> expected = List.of(
                List.of(91, 99)
        );
        long expectedValue = 9009L;
        checkPalindromeWithFactorsMatchesExpected(expected, expectedValue, palindromes, palindromes.lastKey());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("find the smallest palindrome from triple digit factors")
    public void findTheSmallestPalindromeFromTripleDigitFactors() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(100, 999);

        List<List<Integer>> expected = List.of(
                List.of(101, 101)
        );
        long expectedValue = 10201L;
        checkPalindromeWithFactorsMatchesExpected(expected, expectedValue, palindromes, palindromes.firstKey());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("find the largest palindrome from triple digit factors")
    public void findTheLargestPalindromeFromTripleDigitFactors() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(100, 999);

        List<List<Integer>> expected = List.of(
                List.of(913, 993)
        );
        long expectedValue = 906609L;
        checkPalindromeWithFactorsMatchesExpected(expected, expectedValue, palindromes, palindromes.lastKey());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("find the smallest palindrome from four digit factors")
    public void findTheSmallestPalindromeFromFourDigitFactors() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(1000, 9999);

        List<List<Integer>> expected = List.of(
                List.of(1001, 1001)
        );
        long expectedValue = 1002001L;
        checkPalindromeWithFactorsMatchesExpected(expected, expectedValue, palindromes, palindromes.firstKey());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("find the largest palindrome from four digit factors")
    public void findTheLargestPalindromeFromFourDigitFactors() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(1000, 9999);

        List<List<Integer>> expected = List.of(
                List.of(9901, 9999)
        );
        long expectedValue = 99000099L;
        checkPalindromeWithFactorsMatchesExpected(expected, expectedValue, palindromes, palindromes.lastKey());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("empty result for smallest if no palindrome in the range")
    public void emptyResultForSmallestIfNoPalindromeInTheRange() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(1002, 1003);

        assertThat(palindromes.isEmpty()).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("empty result for largest if no palindrome in the range")
    public void emptyResultForLargestIfNoPalindromeInTheRange() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(15, 15);

        assertThat(palindromes.isEmpty()).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("error result for smallest if min is more than max")
    public void errorResultForSmallestIfMinIsMoreThanMax() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> palindromeCalculator.getPalindromeProductsWithFactors(10000, 1))
                .withMessage("invalid input: min must be <= max");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("error result for largest if min is more than max")
    public void errorResultForLargestIfMinIsMoreThanMax() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> palindromeCalculator.getPalindromeProductsWithFactors(2, 1))
                .withMessage("invalid input: min must be <= max");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("smallest product does not use the smallest factor")
    public void smallestProductDoesNotUseTheSmallestFactor() {
        SortedMap<Long, List<List<Integer>>> palindromes =
                palindromeCalculator.getPalindromeProductsWithFactors(3215, 4000);

        List<List<Integer>> expected = List.of(
                List.of(3297, 3333)
        );
        long expectedValue = 10988901L;
        checkPalindromeWithFactorsMatchesExpected(expected, expectedValue, palindromes, palindromes.firstKey());
    }

}
