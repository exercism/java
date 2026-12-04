import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class PrimeCalculatorTest {

    @Test
    @DisplayName("first prime")
    public void firstPrime() {
        assertThat(new PrimeCalculator().nth(1))
                .isEqualTo(2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("second prime")
    public void secondPrime() {
        assertThat(new PrimeCalculator().nth(2))
                .isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("sixth prime")
    public void sixthPrime() {
        assertThat(new PrimeCalculator().nth(6))
                .isEqualTo(13);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("big prime")
    public void bigPrime() {
        assertThat(new PrimeCalculator().nth(10001))
                .isEqualTo(104743);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("there is no zeroth prime")
    public void thereIsNoZerothPrime() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new PrimeCalculator().nth(0));
    }

}
