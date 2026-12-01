import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class BaseConverterTest {

    @Test
    @DisplayName("single bit one to decimal")
    public void singleBitOneToDecimal() {

        assertThat(new BaseConverter(2, new int[]{1})
                .convertToBase(10))
                .containsExactly(1);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("binary to single decimal")
    public void binaryToSingleDecimal() {

        assertThat(new BaseConverter(2, new int[]{1, 0, 1})
                .convertToBase(10))
                .containsExactly(5);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("single decimal to binary")
    public void singleDecimalToBinary() {

        assertThat(new BaseConverter(10, new int[]{5})
                .convertToBase(2))
                .containsExactly(1, 0, 1);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("binary to multiple decimal")
    public void binaryToMultipleDecimal() {

        assertThat(new BaseConverter(2, new int[]{1, 0, 1, 0, 1, 0})
                .convertToBase(10))
                .containsExactly(4, 2);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decimal to binary")
    public void decimalToBinary() {

        assertThat(new BaseConverter(10, new int[]{4, 2})
                .convertToBase(2))
                .containsExactly(
                        1,
                        0,
                        1,
                        0,
                        1,
                        0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("trinary to hexadecimal")
    public void trinaryToHexadecimal() {

        assertThat(new BaseConverter(3, new int[]{1, 1, 2, 0})
                .convertToBase(16))
                .containsExactly(2, 10);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("hexadecimal to trinary")
    public void hexadecimalToTrinary() {

        assertThat(new BaseConverter(16, new int[]{2, 10})
                .convertToBase(3))
                .containsExactly(1, 1, 2, 0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("15-bit integer")
    public void test15BitInteger() {

        assertThat(new BaseConverter(97, new int[]{3, 46, 60})
                .convertToBase(73))
                .containsExactly(6, 10, 45);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("empty list")
    public void emptyList() {

        assertThat(new BaseConverter(2, new int[]{})
                .convertToBase(10))
                .containsExactly(0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("single zero")
    public void singleZero() {

        assertThat(new BaseConverter(10, new int[]{0})
                .convertToBase(2))
                .containsExactly(0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple zeros")
    public void multipleZeros() {

        assertThat(new BaseConverter(10, new int[]{0, 0, 0})
                .convertToBase(2))
                .containsExactly(0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("leading zeros")
    public void leadingZeros() {

        assertThat(new BaseConverter(7, new int[]{0, 6, 0})
                .convertToBase(10))
                .containsExactly(4, 2);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("input base is one")
    public void inputBaseIsOne() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new BaseConverter(1, new int[]{0})
                        .convertToBase(10))
                .withMessage("Bases must be at least 2.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("input base is zero")
    public void inputBaseIsZero() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new BaseConverter(0, new int[]{})
                        .convertToBase(10))
                .withMessage("Bases must be at least 2.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("input base is negative")
    public void inputBaseIsNegative() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new BaseConverter(-2, new int[]{1})
                        .convertToBase(10))
                .withMessage("Bases must be at least 2.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("negative digit")
    public void negativeDigit() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new BaseConverter(2, new int[]{1, -1, 1, 0, 1, 0})
                        .convertToBase(10))
                .withMessage("Digits may not be negative.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("invalid positive digit")
    public void invalidPositiveDigit() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new BaseConverter(2, new int[]{1, 2, 1, 0, 1, 0})
                        .convertToBase(10))
                .withMessage("All digits must be strictly less than the base.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("output base is one")
    public void outputBaseIsOne() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new BaseConverter(2, new int[]{1, 0, 1, 0, 1, 0})
                        .convertToBase(1))
                .withMessage("Bases must be at least 2.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("output base is zero")
    public void outputBaseIsZero() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new BaseConverter(10, new int[]{7})
                        .convertToBase(0))
                .withMessage("Bases must be at least 2.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("output base is negative")
    public void outputBaseIsNegative() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new BaseConverter(2, new int[]{1})
                        .convertToBase(-7))
                .withMessage("Bases must be at least 2.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both bases are negative")
    public void bothBasesAreNegative() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new BaseConverter(-2, new int[]{1})
                        .convertToBase(-7))
                .withMessage("Bases must be at least 2.");

    }

}
