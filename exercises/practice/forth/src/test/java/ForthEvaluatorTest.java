import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class ForthEvaluatorTest {

    private ForthEvaluator forthEvaluator;

    @BeforeEach
    public void setUp() {
        forthEvaluator = new ForthEvaluator();
    }

    @Test
    @DisplayName("parsing and numbers -> numbers just get pushed onto the stack")
    public void parsingAndNumbersNumbersJustGetPushedOntoTheStack() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 3 4 5")))
                .containsExactly(1, 2, 3, 4, 5);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("parsing and numbers -> pushes negative numbers onto the stack")
    public void parsingAndNumbersPushesNegativeNumbersOntoTheStack() {
        assertThat(forthEvaluator.evaluateProgram(List.of("-1 -2 -3 -4 -5")))
                .containsExactly(-1, -2, -3, -4, -5);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("addition -> can add two numbers")
    public void additionCanAddTwoNumbers() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 +")))
                .containsExactly(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("addition -> errors if there is nothing on the stack")
    public void additionErrorsIfThereIsNothingOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("+")))
                .withMessage("Addition requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("addition -> errors if there is only one value on the stack")
    public void additionErrorsIfThereIsOnlyOneValueOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("1 +")))
                .withMessage("Addition requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("addition -> more than two values on the stack")
    public void additionMoreThanTwoValuesOnTheStack() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 3 +")))
                .containsExactly(1, 5);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("subtraction -> can subtract two numbers")
    public void subtractionCanSubtractTwoNumbers() {
        assertThat(forthEvaluator.evaluateProgram(List.of("3 4 -")))
                .containsExactly(-1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("subtraction -> errors if there is nothing on the stack")
    public void subtractionErrorsIfThereIsNothingOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("-")))
                .withMessage("Subtraction requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("subtraction -> errors if there is only one value on the stack")
    public void subtractionErrorsIfThereIsOnlyOneValueOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("1 -")))
                .withMessage("Subtraction requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("subtraction -> more than two values on the stack")
    public void subtractionMoreThanTwoValuesOnTheStack() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 12 3 -")))
                .containsExactly(1, 9);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiplication -> can multiply two numbers")
    public void multiplicationCanMultiplyTwoNumbers() {
        assertThat(forthEvaluator.evaluateProgram(List.of("2 4 *")))
                .containsExactly(8);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiplication -> errors if there is nothing on the stack")
    public void multiplicationErrorsIfThereIsNothingOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("*")))
                .withMessage("Multiplication requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiplication -> errors if there is only one value on the stack")
    public void multiplicationErrorsIfThereIsOnlyOneValueOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("1 *")))
                .withMessage("Multiplication requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiplication -> more than two values on the stack")
    public void multiplicationMoreThanTwoValuesOnTheStack() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 3 *")))
                .containsExactly(1, 6);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("division -> can divide two numbers")
    public void divisionCanDivideTwoNumbers() {
        assertThat(forthEvaluator.evaluateProgram(List.of("12 3 /")))
                .containsExactly(4);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("division -> performs integer division")
    public void divisionPerformsIntegerDivision() {
        assertThat(forthEvaluator.evaluateProgram(List.of("8 3 /")))
                .containsExactly(2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("division -> errors if dividing by zero")
    public void divisionErrorsIfDividingByZero() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("4 0 /")))
                .withMessage("Division by 0 is not allowed");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("division -> errors if there is nothing on the stack")
    public void divisionErrorsIfThereIsNothingOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("/")))
                .withMessage("Division requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("division -> errors if there is only one value on the stack")
    public void divisionErrorsIfThereIsOnlyOneValueOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("1 /")))
                .withMessage("Division requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("division -> more than two values on the stack")
    public void divisionMoreThanTwoValuesOnTheStack() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 12 3 /")))
                .containsExactly(1, 4);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("combined arithmetic -> addition and subtraction")
    public void combinedArithmeticAdditionAndSubtraction() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 + 4 -")))
                .containsExactly(-1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("combined arithmetic -> multiplication and division")
    public void combinedArithmeticMultiplicationAndDivision() {
        assertThat(forthEvaluator.evaluateProgram(List.of("2 4 * 3 /")))
                .containsExactly(2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("combined arithmetic -> multiplication and addition")
    public void combinedArithmeticMultiplicationAndAddition() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 3 4 * +")))
                .containsExactly(13);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("combined arithmetic -> addition and multiplication")
    public void combinedArithmeticAdditionAndMultiplication() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 3 4 + *")))
                .containsExactly(7);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("dup -> copies a value on the stack")
    public void dupCopiesAValueOnTheStack() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 dup")))
                .containsExactly(1, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("dup -> copies the top value on the stack")
    public void dupCopiesTheTopValueOnTheStack() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 dup")))
                .containsExactly(1, 2, 2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("dup -> errors if there is nothing on the stack")
    public void dupErrorsIfThereIsNothingOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("dup")))
                .withMessage("Duplicating requires that the stack contain at least 1 value");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("drop -> removes the top value on the stack if it is the only one")
    public void dropRemovesTheTopValueOnTheStackIfItIsTheOnlyOne() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 drop")))
                .containsExactly();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("drop -> removes the top value on the stack if it is not the only one")
    public void dropRemovesTheTopValueOnTheStackIfItIsNotTheOnlyOne() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 drop")))
                .containsExactly(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("drop -> errors if there is nothing on the stack")
    public void dropErrorsIfThereIsNothingOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("drop")))
                .withMessage("Dropping requires that the stack contain at least 1 value");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("swap -> swaps the top two values on the stack if they are the only ones")
    public void swapSwapsTheTopTwoValuesOnTheStackIfTheyAreTheOnlyOnes() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 swap")))
                .containsExactly(2, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("swap -> swaps the top two values on the stack if they are not the only ones")
    public void swapSwapsTheTopTwoValuesOnTheStackIfTheyAreNotTheOnlyOnes() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 3 swap")))
                .containsExactly(1, 3, 2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("swap -> errors if there is nothing on the stack")
    public void swapErrorsIfThereIsNothingOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("swap")))
                .withMessage("Swapping requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("swap -> errors if there is only one value on the stack")
    public void swapErrorsIfThereIsOnlyOneValueOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("1 swap")))
                .withMessage("Swapping requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("over -> copies the second element if there are only two")
    public void overCopiesTheSecondElementIfThereAreOnlyTwo() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 over")))
                .containsExactly(1, 2, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("over -> copies the second element if there are more than two")
    public void overCopiesTheSecondElementIfThereAreMoreThanTwo() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 3 over")))
                .containsExactly(1, 2, 3, 2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("over -> errors if there is nothing on the stack")
    public void overErrorsIfThereIsNothingOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("over")))
                .withMessage("Overing requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("over -> errors if there is only one value on the stack")
    public void overErrorsIfThereIsOnlyOneValueOnTheStack() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("1 over")))
                .withMessage("Overing requires that the stack contain at least 2 values");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> can consist of built-in words")
    public void userDefinedWordsCanConsistOfBuiltInWords() {
        assertThat(forthEvaluator.evaluateProgram(List.of(": dup-twice dup dup ;", "1 dup-twice")))
                .containsExactly(1, 1, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> execute in the right order")
    public void userDefinedWordsExecuteInTheRightOrder() {
        assertThat(forthEvaluator.evaluateProgram(List.of(": countup 1 2 3 ;", "countup")))
                .containsExactly(1, 2, 3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> can override other user-defined words")
    public void userDefinedWordsCanOverrideOtherUserDefinedWords() {
        assertThat(forthEvaluator.evaluateProgram(List.of(": foo dup ;", ": foo dup dup ;", "1 foo")))
                .containsExactly(1, 1, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> can override built-in words")
    public void userDefinedWordsCanOverrideBuiltInWords() {
        assertThat(forthEvaluator.evaluateProgram(List.of(": swap dup ;", "1 swap")))
                .containsExactly(1, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> can override built-in operators")
    public void userDefinedWordsCanOverrideBuiltInOperators() {
        assertThat(forthEvaluator.evaluateProgram(List.of(": + * ;", "3 4 +")))
                .containsExactly(12);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> can use different words with the same name")
    public void userDefinedWordsCanUseDifferentWordsWithTheSameName() {
        assertThat(forthEvaluator.evaluateProgram(List.of(": foo 5 ;", ": bar foo ;", ": foo 6 ;", "bar foo")))
                .containsExactly(5, 6);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> can define word that uses word with the same name")
    public void userDefinedWordsCanDefineWordThatUsesWordWithTheSameName() {
        assertThat(forthEvaluator.evaluateProgram(List.of(": foo 10 ;", ": foo foo 1 + ;", "foo")))
                .containsExactly(11);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> cannot redefine non-negative numbers")
    public void userDefinedWordsCannotRedefineNonNegativeNumbers() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of(": 1 2 ;")))
                .withMessage("Cannot redefine numbers");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> cannot redefine negative numbers")
    public void userDefinedWordsCannotRedefineNegativeNumbers() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of(": -1 2 ;")))
                .withMessage("Cannot redefine numbers");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> errors if executing a non-existent word")
    public void userDefinedWordsErrorsIfExecutingANonExistentWord() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> forthEvaluator.evaluateProgram(List.of("foo")))
                .withMessage("No definition available for operator \"foo\"");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("user-defined words -> only defines locally")
    public void userDefinedWordsOnlyDefinesLocally() {
        ForthEvaluator firstInstance = new ForthEvaluator();
        ForthEvaluator secondInstance = new ForthEvaluator();

        assertThat(firstInstance.evaluateProgram(List.of(": + - ;", "1 1 +")))
                .containsExactly(0);
        assertThat(secondInstance.evaluateProgram(List.of("1 1 +")))
                .containsExactly(2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("case-insensitivity -> DUP is case-insensitive")
    public void caseInsensitivityDupIsCaseInsensitive() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 DUP Dup dup")))
                .containsExactly(1, 1, 1, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("case-insensitivity -> DROP is case-insensitive")
    public void caseInsensitivityDropIsCaseInsensitive() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 3 4 DROP Drop drop")))
                .containsExactly(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("case-insensitivity -> SWAP is case-insensitive")
    public void caseInsensitivitySwapIsCaseInsensitive() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 SWAP 3 Swap 4 swap")))
                .containsExactly(2, 3, 4, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("case-insensitivity -> OVER is case-insensitive")
    public void caseInsensitivityOverIsCaseInsensitive() {
        assertThat(forthEvaluator.evaluateProgram(List.of("1 2 OVER Over over")))
                .containsExactly(1, 2, 1, 2, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("case-insensitivity -> user-defined words are case-insensitive")
    public void caseInsensitivityUserDefinedWordsAreCaseInsensitive() {
        assertThat(forthEvaluator.evaluateProgram(List.of(": foo dup ;", "1 FOO Foo foo")))
                .containsExactly(1, 1, 1, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("case-insensitivity -> definitions are case-insensitive")
    public void caseInsensitivityDefinitionsAreCaseInsensitive() {
        assertThat(forthEvaluator.evaluateProgram(List.of(": SWAP DUP Dup dup ;", "1 swap")))
                .containsExactly(1, 1, 1, 1);
    }

}
