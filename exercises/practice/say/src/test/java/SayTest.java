import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class SayTest {

    @Test
    @DisplayName("zero")
    public void zero() {
        assertThat(new Say().say(0))
                .isEqualTo("zero");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one")
    public void one() {
        assertThat(new Say().say(1))
                .isEqualTo("one");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("fourteen")
    public void fourteen() {
        assertThat(new Say().say(14))
                .isEqualTo("fourteen");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("twenty")
    public void twenty() {
        assertThat(new Say().say(20))
                .isEqualTo("twenty");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("twenty-two")
    public void twentyTwo() {
        assertThat(new Say().say(22))
                .isEqualTo("twenty-two");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("thirty")
    public void thirty() {
        assertThat(new Say().say(30))
                .isEqualTo("thirty");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ninety-nine")
    public void ninetyNine() {
        assertThat(new Say().say(99))
                .isEqualTo("ninety-nine");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one hundred")
    public void oneHundred() {
        assertThat(new Say().say(100))
                .isEqualTo("one hundred");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one hundred twenty-three")
    public void oneHundredTwentyThree() {
        assertThat(new Say().say(123))
                .isEqualTo("one hundred twenty-three");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two hundred")
    public void twoHundred() {
        assertThat(new Say().say(200))
                .isEqualTo("two hundred");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("nine hundred ninety-nine")
    public void nineHundredNinetyNine() {
        assertThat(new Say().say(999))
                .isEqualTo("nine hundred ninety-nine");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one thousand")
    public void oneThousand() {
        assertThat(new Say().say(1000))
                .isEqualTo("one thousand");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one thousand two hundred thirty-four")
    public void oneThousandTwoHundredThirtyFour() {
        assertThat(new Say().say(1234))
                .isEqualTo("one thousand two hundred thirty-four");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one million")
    public void oneMillion() {
        assertThat(new Say().say(1000000))
                .isEqualTo("one million");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one million two thousand three hundred forty-five")
    public void oneMillionTwoThousandThreeHundredFortyFive() {
        assertThat(new Say().say(1002345))
                .isEqualTo("one million two thousand three hundred forty-five");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one billion")
    public void oneBillion() {
        assertThat(new Say().say(1000000000))
                .isEqualTo("one billion");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a big number")
    public void aBigNumber() {
        assertThat(new Say().say(987654321123L))
                .isEqualTo("nine hundred eighty-seven billion six hundred fifty-four million "
                        + "three hundred twenty-one thousand one hundred twenty-three");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("numbers below zero are out of range")
    public void numbersBelowZeroAreOutOfRange() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Say().say(-1))
                .withMessage("input out of range");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("numbers above 999,999,999,999 are out of range")
    public void numbersAbove999999999999AreOutOfRange() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Say().say(1000000000000L))
                .withMessage("input out of range");
    }

}
