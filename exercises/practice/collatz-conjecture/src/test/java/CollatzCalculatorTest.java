import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class CollatzCalculatorTest {

    @Test
    @DisplayName("zero steps for one")
    public void zeroStepsForOne() {
        assertThat(new CollatzCalculator().computeStepCount(1))
                .isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("divide if even")
    public void divideIfEven() {
        assertThat(new CollatzCalculator().computeStepCount(16))
                .isEqualTo(4);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("even and odd steps")
    public void evenAndOddSteps() {
        assertThat(new CollatzCalculator().computeStepCount(12))
                .isEqualTo(9);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("large number of even and odd steps")
    public void largeNumberOfEvenAndOddSteps() {
        assertThat(new CollatzCalculator().computeStepCount(1000000))
                .isEqualTo(152);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("zero is an error")
    public void zeroIsAnError() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new CollatzCalculator().computeStepCount(0))
                .withMessage("Only positive integers are allowed");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("negative value is an error")
    public void negativeValueIsAnError() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new CollatzCalculator().computeStepCount(-15))
                .withMessage("Only positive integers are allowed");
    }

}
