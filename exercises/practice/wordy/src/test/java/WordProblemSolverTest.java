import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class WordProblemSolverTest {

    private WordProblemSolver solver;

    @BeforeEach
    public void setUp() {
        solver = new WordProblemSolver();
    }

    @Test
    @DisplayName("just a number")
    public void justANumber() {

        assertThat(solver.solve("What is 5?")).isEqualTo(5);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("addition")
    public void addition() {

        assertThat(solver.solve("What is 1 plus 1?")).isEqualTo(2);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("more addition")
    public void moreAddition() {

        assertThat(solver.solve("What is 53 plus 2?")).isEqualTo(55);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("addition with negative numbers")
    public void additionWithNegativeNumbers() {

        assertThat(solver.solve("What is -1 plus -10?")).isEqualTo(-11);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("large addition")
    public void largeAddition() {

        assertThat(solver.solve("What is 123 plus 45678?")).isEqualTo(45801);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("subtraction")
    public void subtraction() {

        assertThat(solver.solve("What is 4 minus -12?")).isEqualTo(16);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiplication")
    public void multiplication() {

        assertThat(solver.solve("What is -3 multiplied by 25?")).isEqualTo(-75);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("division")
    public void division() {

        assertThat(solver.solve("What is 33 divided by -3?")).isEqualTo(-11);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple additions")
    public void multipleAdditions() {

        assertThat(solver.solve("What is 1 plus 1 plus 1?")).isEqualTo(3);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("addition and subtraction")
    public void additionAndSubtraction() {

        assertThat(solver.solve("What is 1 plus 5 minus -2?")).isEqualTo(8);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple subtraction")
    public void multipleSubtraction() {

        assertThat(solver.solve("What is 20 minus 4 minus 13?")).isEqualTo(3);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("subtraction then addition")
    public void subtractionThenAddition() {

        assertThat(solver.solve("What is 17 minus 6 plus 3?")).isEqualTo(14);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple multiplication")
    public void multipleMultiplication() {

        assertThat(solver.solve("What is 2 multiplied by -2 multiplied by 3?")).isEqualTo(-12);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("addition and multiplication")
    public void additionAndMultiplication() {

        assertThat(solver.solve("What is -3 plus 7 multiplied by -2?")).isEqualTo(-8);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple division")
    public void multipleDivision() {

        assertThat(solver.solve("What is -12 divided by 2 divided by -3?")).isEqualTo(2);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("unknown operation")
    public void unknownOperation() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> solver.solve("What is 52 cubed?"))
                .withMessage("I'm sorry, I don't understand the question!");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Non math question")
    public void nonMathQuestion() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> solver.solve("Who is the President of the United States?"))
                .withMessage("I'm sorry, I don't understand the question!");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reject problem missing an operand")
    public void rejectProblemMissingAnOperand() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> solver.solve("What is 1 plus?"))
                .withMessage("I'm sorry, I don't understand the question!");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reject problem with no operands or operators")
    public void rejectProblemWithNoOperandsOrOperators() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> solver.solve("What is?"))
                .withMessage("I'm sorry, I don't understand the question!");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reject two operations in a row")
    public void rejectTwoOperationsInARow() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> solver.solve("What is 1 plus plus 2?"))
                .withMessage("I'm sorry, I don't understand the question!");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reject two numbers in a row")
    public void rejectTwoNumbersInARow() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> solver.solve("What is 1 plus 2 1?"))
                .withMessage("I'm sorry, I don't understand the question!");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reject postfix notation")
    public void rejectPostfixNotation() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> solver.solve("What is 1 2 plus?"))
                .withMessage("I'm sorry, I don't understand the question!");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reject prefix notation")
    public void rejectPrefixNotation() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> solver.solve("What is plus 1 2?"))
                .withMessage("I'm sorry, I don't understand the question!");

    }

}
