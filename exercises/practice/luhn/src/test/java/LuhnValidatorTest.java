import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LuhnValidatorTest {

    @Test
    @DisplayName("single digit strings can not be valid")
    public void singleDigitStringsCanNotBeValid() {
        assertThat(new LuhnValidator().isValid("1"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a single zero is invalid")
    public void aSingleZeroIsInvalid() {
        assertThat(new LuhnValidator().isValid("0"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a simple valid SIN that remains valid if reversed")
    public void aSimpleValidSinThatRemainsValidIfReversed() {
        assertThat(new LuhnValidator().isValid("059"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a simple valid SIN that becomes invalid if reversed")
    public void aSimpleValidSinThatBecomesInvalidIfReversed() {
        assertThat(new LuhnValidator().isValid("59"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a valid Canadian SIN")
    public void aValidCanadianSin() {
        assertThat(new LuhnValidator().isValid("055 444 285"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("invalid Canadian SIN")
    public void invalidCanadianSin() {
        assertThat(new LuhnValidator().isValid("055 444 286"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("invalid credit card")
    public void invalidCreditCard() {
        assertThat(new LuhnValidator().isValid("8273 1232 7352 0569"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("invalid long number with an even remainder")
    public void invalidLongNumberWithAnEvenRemainder() {
        assertThat(new LuhnValidator().isValid("1 2345 6789 1234 5678 9012"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("invalid long number with a remainder divisible by 5")
    public void invalidLongNumberWithARemainderDivisibleBy5() {
        assertThat(new LuhnValidator().isValid("1 2345 6789 1234 5678 9013"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("valid number with an even number of digits")
    public void validNumberWithAnEvenNumberOfDigits() {
        assertThat(new LuhnValidator().isValid("095 245 88"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("valid number with an odd number of spaces")
    public void validNumberWithAnOddNumberOfSpaces() {
        assertThat(new LuhnValidator().isValid("234 567 891 234"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("valid strings with a non-digit added at the end become invalid")
    public void validStringsWithANonDigitAddedAtTheEndBecomeInvalid() {
        assertThat(new LuhnValidator().isValid("059a"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("valid strings with punctuation included become invalid")
    public void validStringsWithPunctuationIncludedBecomeInvalid() {
        assertThat(new LuhnValidator().isValid("055-444-285"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("valid strings with symbols included become invalid")
    public void validStringsWithSymbolsIncludedBecomeInvalid() {
        assertThat(new LuhnValidator().isValid("055# 444$ 285"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("single zero with space is invalid")
    public void singleZeroWithSpaceIsInvalid() {
        assertThat(new LuhnValidator().isValid(" 0"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("more than a single zero is valid")
    public void moreThanASingleZeroIsValid() {
        assertThat(new LuhnValidator().isValid("0000 0"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("input digit 9 is correctly converted to output digit 9")
    public void inputDigit9IsCorrectlyConvertedToOutputDigit9() {
        assertThat(new LuhnValidator().isValid("091"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("very long input is valid")
    public void veryLongInputIsValid() {
        assertThat(new LuhnValidator().isValid("9999999999 9999999999 9999999999 9999999999"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("valid luhn with an odd number of digits and non zero first digit")
    public void validLuhnWithAnOddNumberOfDigitsAndNonZeroFirstDigit() {
        assertThat(new LuhnValidator().isValid("109"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("using ascii value for non-doubled non-digit isn't allowed")
    public void usingAsciiValueForNonDoubledNonDigitIsnTAllowed() {
        assertThat(new LuhnValidator().isValid("055b 444 285"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("using ascii value for doubled non-digit isn't allowed")
    public void usingAsciiValueForDoubledNonDigitIsnTAllowed() {
        assertThat(new LuhnValidator().isValid(":9"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("non-numeric, non-space char in the middle with a sum that's divisible "
            + "by 10 isn't allowed")
    public void nonNumericNonSpaceCharInTheMiddleWithASumThatSDivisibleBy10IsnTAl() {
        assertThat(new LuhnValidator().isValid("59%59"))
                .isFalse();
    }

}
