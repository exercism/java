import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class GrainsTest {

    private Grains grains;

    @BeforeEach
    public void setUp() {
        grains = new Grains();
    }

    @Test
    @DisplayName("returns the number of grains on the square -> grains on square 1")
    public void returnsTheNumberOfGrainsOnTheSquareGrainsOnSquare1() {

        assertThat(grains.grainsOnSquare(1))
                .isEqualTo(new BigInteger("1"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the number of grains on the square -> grains on square 2")
    public void returnsTheNumberOfGrainsOnTheSquareGrainsOnSquare2() {

        assertThat(grains.grainsOnSquare(2))
                .isEqualTo(new BigInteger("2"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the number of grains on the square -> grains on square 3")
    public void returnsTheNumberOfGrainsOnTheSquareGrainsOnSquare3() {

        assertThat(grains.grainsOnSquare(3))
                .isEqualTo(new BigInteger("4"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the number of grains on the square -> grains on square 4")
    public void returnsTheNumberOfGrainsOnTheSquareGrainsOnSquare4() {

        assertThat(grains.grainsOnSquare(4))
                .isEqualTo(new BigInteger("8"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the number of grains on the square -> grains on square 16")
    public void returnsTheNumberOfGrainsOnTheSquareGrainsOnSquare16() {

        assertThat(grains.grainsOnSquare(16))
                .isEqualTo(new BigInteger("32768"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the number of grains on the square -> grains on square 32")
    public void returnsTheNumberOfGrainsOnTheSquareGrainsOnSquare32() {

        assertThat(grains.grainsOnSquare(32))
                .isEqualTo(new BigInteger("2147483648"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the number of grains on the square -> grains on square 64")
    public void returnsTheNumberOfGrainsOnTheSquareGrainsOnSquare64() {

        assertThat(grains.grainsOnSquare(64))
                .isEqualTo(new BigInteger("9223372036854775808"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the number of grains on the square -> square 0 is invalid")
    public void returnsTheNumberOfGrainsOnTheSquareSquare0IsInvalid() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> grains.grainsOnSquare(0))
                .withMessage("square must be between 1 and 64");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the number of grains on the square -> negative square is invalid")
    public void returnsTheNumberOfGrainsOnTheSquareNegativeSquareIsInvalid() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> grains.grainsOnSquare(-1))
                .withMessage("square must be between 1 and 64");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the number of grains on the square -> square greater than 64 is invalid")
    public void returnsTheNumberOfGrainsOnTheSquareSquareGreaterThan64IsInvalid() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> grains.grainsOnSquare(65))
                .withMessage("square must be between 1 and 64");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the total number of grains on the board")
    public void returnsTheTotalNumberOfGrainsOnTheBoard() {

        assertThat(grains.grainsOnBoard())
                .isEqualTo(new BigInteger("18446744073709551615"));

    }

}
