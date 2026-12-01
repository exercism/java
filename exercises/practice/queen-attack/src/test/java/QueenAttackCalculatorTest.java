import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class QueenAttackCalculatorTest {

    @Test
    @DisplayName("Test creation of Queens with valid and invalid positions -> queen with "
            + "a valid position")
    public void testCreationOfQueensWithValidAndInvalidPositionsQueenWithAValidPo() {

        new Queen(2, 2);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test creation of Queens with valid and invalid positions -> queen must "
            + "have positive row")
    public void testCreationOfQueensWithValidAndInvalidPositionsQueenMustHavePosi() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Queen(-2, 2));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test creation of Queens with valid and invalid positions -> queen must "
            + "have row on board")
    public void testCreationOfQueensWithValidAndInvalidPositionsQueenMustHaveRowO() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Queen(8, 4));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test creation of Queens with valid and invalid positions -> queen must "
            + "have positive column")
    public void testCreationOfQueensWithValidAndInvalidPositionsQueenMustHavePosi2() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Queen(2, -2));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test creation of Queens with valid and invalid positions -> queen must "
            + "have column on board")
    public void testCreationOfQueensWithValidAndInvalidPositionsQueenMustHaveColu() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Queen(4, 8));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test the ability of one queen to attack another -> cannot attack")
    public void testTheAbilityOfOneQueenToAttackAnotherCannotAttack() {

        QueenAttackCalculator calculator = new QueenAttackCalculator(
                new Queen(2, 4),
                new Queen(6, 6)
        );

        assertThat(calculator.canQueensAttackOneAnother()).isFalse();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test the ability of one queen to attack another -> can attack on same row")
    public void testTheAbilityOfOneQueenToAttackAnotherCanAttackOnSameRow() {

        QueenAttackCalculator calculator = new QueenAttackCalculator(
                new Queen(2, 4),
                new Queen(2, 6)
        );

        assertThat(calculator.canQueensAttackOneAnother()).isTrue();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test the ability of one queen to attack another -> can attack on same column")
    public void testTheAbilityOfOneQueenToAttackAnotherCanAttackOnSameColumn() {

        QueenAttackCalculator calculator = new QueenAttackCalculator(
                new Queen(4, 5),
                new Queen(2, 5)
        );

        assertThat(calculator.canQueensAttackOneAnother()).isTrue();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test the ability of one queen to attack another -> can attack on first diagonal")
    public void testTheAbilityOfOneQueenToAttackAnotherCanAttackOnFirstDiagonal() {

        QueenAttackCalculator calculator = new QueenAttackCalculator(
                new Queen(2, 2),
                new Queen(0, 4)
        );

        assertThat(calculator.canQueensAttackOneAnother()).isTrue();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test the ability of one queen to attack another -> can attack on second diagonal")
    public void testTheAbilityOfOneQueenToAttackAnotherCanAttackOnSecondDiagonal() {

        QueenAttackCalculator calculator = new QueenAttackCalculator(
                new Queen(2, 2),
                new Queen(3, 1)
        );

        assertThat(calculator.canQueensAttackOneAnother()).isTrue();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test the ability of one queen to attack another -> can attack on third diagonal")
    public void testTheAbilityOfOneQueenToAttackAnotherCanAttackOnThirdDiagonal() {

        QueenAttackCalculator calculator = new QueenAttackCalculator(
                new Queen(2, 2),
                new Queen(1, 1)
        );

        assertThat(calculator.canQueensAttackOneAnother()).isTrue();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test the ability of one queen to attack another -> can attack on fourth diagonal")
    public void testTheAbilityOfOneQueenToAttackAnotherCanAttackOnFourthDiagonal() {

        QueenAttackCalculator calculator = new QueenAttackCalculator(
                new Queen(1, 7),
                new Queen(0, 6)
        );

        assertThat(calculator.canQueensAttackOneAnother()).isTrue();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Test the ability of one queen to attack another -> cannot attack if "
            + "falling diagonals are only the same when reflected across the longest "
            + "falling diagonal")
    public void testTheAbilityOfOneQueenToAttackAnotherCannotAttackIfFallingDiago() {

        QueenAttackCalculator calculator = new QueenAttackCalculator(
                new Queen(4, 1),
                new Queen(2, 5)
        );

        assertThat(calculator.canQueensAttackOneAnother()).isFalse();

    }

}
