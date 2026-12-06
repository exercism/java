import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ArmstrongNumbersTest {

    @Test
    @DisplayName("Zero is an Armstrong number")
    public void zeroIsAnArmstrongNumber() {
        assertThat(new ArmstrongNumbers().isArmstrongNumber(0))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Single-digit numbers are Armstrong numbers")
    public void singleDigitNumbersAreArmstrongNumbers() {
        assertThat(new ArmstrongNumbers().isArmstrongNumber(5))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("There are no two-digit Armstrong numbers")
    public void thereAreNoTwoDigitArmstrongNumbers() {
        assertThat(new ArmstrongNumbers().isArmstrongNumber(10))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Three-digit number that is an Armstrong number")
    public void threeDigitNumberThatIsAnArmstrongNumber() {
        assertThat(new ArmstrongNumbers().isArmstrongNumber(153))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Three-digit number that is not an Armstrong number")
    public void threeDigitNumberThatIsNotAnArmstrongNumber() {
        assertThat(new ArmstrongNumbers().isArmstrongNumber(100))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Four-digit number that is an Armstrong number")
    public void fourDigitNumberThatIsAnArmstrongNumber() {
        assertThat(new ArmstrongNumbers().isArmstrongNumber(9474))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Four-digit number that is not an Armstrong number")
    public void fourDigitNumberThatIsNotAnArmstrongNumber() {
        assertThat(new ArmstrongNumbers().isArmstrongNumber(9475))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Seven-digit number that is an Armstrong number")
    public void sevenDigitNumberThatIsAnArmstrongNumber() {
        assertThat(new ArmstrongNumbers().isArmstrongNumber(9926315))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Seven-digit number that is not an Armstrong number")
    public void sevenDigitNumberThatIsNotAnArmstrongNumber() {
        assertThat(new ArmstrongNumbers().isArmstrongNumber(9926314))
                .isFalse();
    }

}
