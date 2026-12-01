import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class DifferenceOfSquaresCalculatorTest {

    @Test
    @DisplayName("Square the sum of the numbers up to the given number -> square of sum 1")
    public void squareTheSumOfTheNumbersUpToTheGivenNumberSquareOfSum1() {
        assertThat(new DifferenceOfSquaresCalculator().computeSquareOfSumTo(1))
                .isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Square the sum of the numbers up to the given number -> square of sum 5")
    public void squareTheSumOfTheNumbersUpToTheGivenNumberSquareOfSum5() {
        assertThat(new DifferenceOfSquaresCalculator().computeSquareOfSumTo(5))
                .isEqualTo(225);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Square the sum of the numbers up to the given number -> square of sum 100")
    public void squareTheSumOfTheNumbersUpToTheGivenNumberSquareOfSum100() {
        assertThat(new DifferenceOfSquaresCalculator().computeSquareOfSumTo(100))
                .isEqualTo(25502500);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sum the squares of the numbers up to the given number -> sum of squares 1")
    public void sumTheSquaresOfTheNumbersUpToTheGivenNumberSumOfSquares1() {
        assertThat(new DifferenceOfSquaresCalculator().computeSumOfSquaresTo(1))
                .isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sum the squares of the numbers up to the given number -> sum of squares 5")
    public void sumTheSquaresOfTheNumbersUpToTheGivenNumberSumOfSquares5() {
        assertThat(new DifferenceOfSquaresCalculator().computeSumOfSquaresTo(5))
                .isEqualTo(55);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sum the squares of the numbers up to the given number -> sum of squares 100")
    public void sumTheSquaresOfTheNumbersUpToTheGivenNumberSumOfSquares100() {
        assertThat(new DifferenceOfSquaresCalculator().computeSumOfSquaresTo(100))
                .isEqualTo(338350);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Subtract sum of squares from square of sums -> difference of squares 1")
    public void subtractSumOfSquaresFromSquareOfSumsDifferenceOfSquares1() {
        assertThat(new DifferenceOfSquaresCalculator().computeDifferenceOfSquares(1))
                .isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Subtract sum of squares from square of sums -> difference of squares 5")
    public void subtractSumOfSquaresFromSquareOfSumsDifferenceOfSquares5() {
        assertThat(new DifferenceOfSquaresCalculator().computeDifferenceOfSquares(5))
                .isEqualTo(170);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Subtract sum of squares from square of sums -> difference of squares 100")
    public void subtractSumOfSquaresFromSquareOfSumsDifferenceOfSquares100() {
        assertThat(new DifferenceOfSquaresCalculator().computeDifferenceOfSquares(100))
                .isEqualTo(25164150);
    }

}
