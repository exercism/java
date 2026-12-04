import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class NaturalNumberTest {

    @Test
    @DisplayName("Perfect numbers -> Smallest perfect number is classified correctly")
    public void perfectNumbersSmallestPerfectNumberIsClassifiedCorrectly() {
        assertThat(new NaturalNumber(6).getClassification())
                .isEqualTo(Classification.PERFECT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Perfect numbers -> Medium perfect number is classified correctly")
    public void perfectNumbersMediumPerfectNumberIsClassifiedCorrectly() {
        assertThat(new NaturalNumber(28).getClassification())
                .isEqualTo(Classification.PERFECT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Perfect numbers -> Large perfect number is classified correctly")
    public void perfectNumbersLargePerfectNumberIsClassifiedCorrectly() {
        assertThat(new NaturalNumber(33550336).getClassification())
                .isEqualTo(Classification.PERFECT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Abundant numbers -> Smallest abundant number is classified correctly")
    public void abundantNumbersSmallestAbundantNumberIsClassifiedCorrectly() {
        assertThat(new NaturalNumber(12).getClassification())
                .isEqualTo(Classification.ABUNDANT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Abundant numbers -> Medium abundant number is classified correctly")
    public void abundantNumbersMediumAbundantNumberIsClassifiedCorrectly() {
        assertThat(new NaturalNumber(30).getClassification())
                .isEqualTo(Classification.ABUNDANT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Abundant numbers -> Large abundant number is classified correctly")
    public void abundantNumbersLargeAbundantNumberIsClassifiedCorrectly() {
        assertThat(new NaturalNumber(33550335).getClassification())
                .isEqualTo(Classification.ABUNDANT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Deficient numbers -> Smallest prime deficient number is classified correctly")
    public void deficientNumbersSmallestPrimeDeficientNumberIsClassifiedCorrectly() {
        assertThat(new NaturalNumber(2).getClassification())
                .isEqualTo(Classification.DEFICIENT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Deficient numbers -> Smallest non-prime deficient number is classified correctly")
    public void deficientNumbersSmallestNonPrimeDeficientNumberIsClassifiedCorrec() {
        assertThat(new NaturalNumber(4).getClassification())
                .isEqualTo(Classification.DEFICIENT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Deficient numbers -> Medium deficient number is classified correctly")
    public void deficientNumbersMediumDeficientNumberIsClassifiedCorrectly() {
        assertThat(new NaturalNumber(32).getClassification())
                .isEqualTo(Classification.DEFICIENT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Deficient numbers -> Large deficient number is classified correctly")
    public void deficientNumbersLargeDeficientNumberIsClassifiedCorrectly() {
        assertThat(new NaturalNumber(33550337).getClassification())
                .isEqualTo(Classification.DEFICIENT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Deficient numbers -> Edge case (no factors other than itself) is classified correctly")
    public void deficientNumbersEdgeCaseNoFactorsOtherThanItselfIsClassifiedCorre() {
        assertThat(new NaturalNumber(1).getClassification())
                .isEqualTo(Classification.DEFICIENT);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Invalid inputs -> Zero is rejected (as it is not a positive integer)")
    public void invalidInputsZeroIsRejectedAsItIsNotAPositiveInteger() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new NaturalNumber(0))
                .withMessage("You must supply a natural number (positive integer)");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Invalid inputs -> Negative integer is rejected (as it is not a positive integer)")
    public void invalidInputsNegativeIntegerIsRejectedAsItIsNotAPositiveInteger() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new NaturalNumber(-1))
                .withMessage("You must supply a natural number (positive integer)");
    }

}
