import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class PrimeFactorsCalculatorTest {

    @Test
    @DisplayName("no factors")
    public void noFactors() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(1L))
                .isEqualTo(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("prime number")
    public void primeNumber() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(2L))
                .isEqualTo(List.of(2L));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("another prime number")
    public void anotherPrimeNumber() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(3L))
                .isEqualTo(List.of(3L));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("square of a prime")
    public void squareOfAPrime() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(9L))
                .isEqualTo(List.of(3L, 3L));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("product of first prime")
    public void productOfFirstPrime() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(4L))
                .isEqualTo(List.of(2L, 2L));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("cube of a prime")
    public void cubeOfAPrime() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(8L))
                .isEqualTo(List.of(2L, 2L, 2L));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("product of second prime")
    public void productOfSecondPrime() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(27L))
                .isEqualTo(List.of(3L, 3L, 3L));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("product of third prime")
    public void productOfThirdPrime() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(625L))
                .isEqualTo(List.of(5L, 5L, 5L, 5L));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("product of first and second prime")
    public void productOfFirstAndSecondPrime() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(6L))
                .isEqualTo(List.of(2L, 3L));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("product of primes and non-primes")
    public void productOfPrimesAndNonPrimes() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(12L))
                .isEqualTo(List.of(2L, 2L, 3L));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("product of primes")
    public void productOfPrimes() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(901255L))
                .isEqualTo(List.of(5L, 17L, 23L, 461L));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("factors include a large prime")
    public void factorsIncludeALargePrime() {
        assertThat(new PrimeFactorsCalculator().calculatePrimeFactorsOf(93819012551L))
                .isEqualTo(List.of(11L, 9539L, 894119L));
    }

}
