import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class LargestSeriesProductCalculatorTest {

    @Test
    @DisplayName("finds the largest product if span equals length")
    public void findsTheLargestProductIfSpanEqualsLength() {

        assertThat(new LargestSeriesProductCalculator("29")
                .calculateLargestProductForSeriesLength(2))
                .isEqualTo(18L);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can find the largest product of 2 with numbers in order")
    public void canFindTheLargestProductOf2WithNumbersInOrder() {

        assertThat(new LargestSeriesProductCalculator("0123456789")
                .calculateLargestProductForSeriesLength(2))
                .isEqualTo(72L);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can find the largest product of 2")
    public void canFindTheLargestProductOf2() {

        assertThat(new LargestSeriesProductCalculator("576802143")
                .calculateLargestProductForSeriesLength(2))
                .isEqualTo(48L);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can find the largest product of 3 with numbers in order")
    public void canFindTheLargestProductOf3WithNumbersInOrder() {

        assertThat(new LargestSeriesProductCalculator("0123456789")
                .calculateLargestProductForSeriesLength(3))
                .isEqualTo(504L);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can find the largest product of 3")
    public void canFindTheLargestProductOf3() {

        assertThat(new LargestSeriesProductCalculator("1027839564")
                .calculateLargestProductForSeriesLength(3))
                .isEqualTo(270L);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can find the largest product of 5 with numbers in order")
    public void canFindTheLargestProductOf5WithNumbersInOrder() {

        assertThat(new LargestSeriesProductCalculator("0123456789")
                .calculateLargestProductForSeriesLength(5))
                .isEqualTo(15120L);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can get the largest product of a big number")
    public void canGetTheLargestProductOfABigNumber() {

        assertThat(new LargestSeriesProductCalculator("73167176531330624919225119674426574742355349194934")
                .calculateLargestProductForSeriesLength(6))
                .isEqualTo(23520L);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reports zero if the only digits are zero")
    public void reportsZeroIfTheOnlyDigitsAreZero() {

        assertThat(new LargestSeriesProductCalculator("0000")
                .calculateLargestProductForSeriesLength(2))
                .isEqualTo(0L);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reports zero if all spans include zero")
    public void reportsZeroIfAllSpansIncludeZero() {

        assertThat(new LargestSeriesProductCalculator("99099")
                .calculateLargestProductForSeriesLength(3))
                .isEqualTo(0L);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rejects invalid character in digits")
    public void rejectsInvalidCharacterInDigits() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new LargestSeriesProductCalculator("1234a5")
                        .calculateLargestProductForSeriesLength(2))
                .withMessage("String to search may only contain digits.");

    }

}
