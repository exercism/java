import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class KillerSudokuHelperTest {

    private KillerSudokuHelper helper;

    @BeforeEach
    public void setUp() {
        helper = new KillerSudokuHelper();
    }

    @Test
    @DisplayName("Trivial 1-digit cages -> 1")
    public void trivial1DigitCages1() {

        assertThat(helper.combinationsInCage(
                1,
                1))
                .isEqualTo(List.of(List.of(1)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Trivial 1-digit cages -> 2")
    public void trivial1DigitCages2() {

        assertThat(helper.combinationsInCage(
                2,
                1))
                .isEqualTo(List.of(List.of(2)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Trivial 1-digit cages -> 3")
    public void trivial1DigitCages3() {

        assertThat(helper.combinationsInCage(
                3,
                1))
                .isEqualTo(List.of(List.of(3)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Trivial 1-digit cages -> 4")
    public void trivial1DigitCages4() {

        assertThat(helper.combinationsInCage(
                4,
                1))
                .isEqualTo(List.of(List.of(4)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Trivial 1-digit cages -> 5")
    public void trivial1DigitCages5() {

        assertThat(helper.combinationsInCage(
                5,
                1))
                .isEqualTo(List.of(List.of(5)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Trivial 1-digit cages -> 6")
    public void trivial1DigitCages6() {

        assertThat(helper.combinationsInCage(
                6,
                1))
                .isEqualTo(List.of(List.of(6)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Trivial 1-digit cages -> 7")
    public void trivial1DigitCages7() {

        assertThat(helper.combinationsInCage(
                7,
                1))
                .isEqualTo(List.of(List.of(7)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Trivial 1-digit cages -> 8")
    public void trivial1DigitCages8() {

        assertThat(helper.combinationsInCage(
                8,
                1))
                .isEqualTo(List.of(List.of(8)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Trivial 1-digit cages -> 9")
    public void trivial1DigitCages9() {

        assertThat(helper.combinationsInCage(
                9,
                1))
                .isEqualTo(List.of(List.of(9)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cage with sum 45 contains all digits 1:9")
    public void cageWithSum45ContainsAllDigits19() {

        assertThat(helper.combinationsInCage(
                45,
                9))
                .isEqualTo(List.of(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cage with only 1 possible combination")
    public void cageWithOnly1PossibleCombination() {

        assertThat(helper.combinationsInCage(
                7,
                3))
                .isEqualTo(List.of(List.of(1, 2, 4)));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cage with several combinations")
    public void cageWithSeveralCombinations() {

        assertThat(helper.combinationsInCage(
                10,
                2))
                .isEqualTo(List.of(
                List.of(1, 9),
                List.of(2, 8),
                List.of(3, 7),
                List.of(4, 6)
        ));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cage with several combinations that is restricted")
    public void cageWithSeveralCombinationsThatIsRestricted() {

        assertThat(helper.combinationsInCage(
                10,
                2,
                List.of(1, 4)))
                .isEqualTo(List.of(List.of(2, 8), List.of(3, 7)));

    }

}
