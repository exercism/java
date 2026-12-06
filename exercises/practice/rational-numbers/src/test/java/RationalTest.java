import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

public class RationalTest {

    private static final double DOUBLE_EQUALITY_TOLERANCE = 1e-8;

    private void assertDoublesEqual(double x, double y) {
        assertThat(x).isCloseTo(y, within(DOUBLE_EQUALITY_TOLERANCE));
    }

    @Test
    @DisplayName("Arithmetic -> Addition -> Add two positive rational numbers")
    public void arithmeticAdditionAddTwoPositiveRationalNumbers() {
        Rational expected = new Rational(7, 6);
        Rational actual = new Rational(1, 2)
                .add(new Rational(2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Addition -> Add a positive rational number and a "
            + "negative rational number")
    public void arithmeticAdditionAddAPositiveRationalNumberAndANegativeRationalN() {
        Rational expected = new Rational(-1, 6);
        Rational actual = new Rational(1, 2)
                .add(new Rational(-2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Addition -> Add two negative rational numbers")
    public void arithmeticAdditionAddTwoNegativeRationalNumbers() {
        Rational expected = new Rational(-7, 6);
        Rational actual = new Rational(-1, 2)
                .add(new Rational(-2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Addition -> Add a rational number to its additive inverse")
    public void arithmeticAdditionAddARationalNumberToItsAdditiveInverse() {
        Rational expected = new Rational(0, 1);
        Rational actual = new Rational(1, 2)
                .add(new Rational(-1, 2));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Subtraction -> Subtract two positive rational numbers")
    public void arithmeticSubtractionSubtractTwoPositiveRationalNumbers() {
        Rational expected = new Rational(-1, 6);
        Rational actual = new Rational(1, 2)
                .subtract(new Rational(2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Subtraction -> Subtract a positive rational number and a "
            + "negative rational number")
    public void arithmeticSubtractionSubtractAPositiveRationalNumberAndANegativeR() {
        Rational expected = new Rational(7, 6);
        Rational actual = new Rational(1, 2)
                .subtract(new Rational(-2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Subtraction -> Subtract two negative rational numbers")
    public void arithmeticSubtractionSubtractTwoNegativeRationalNumbers() {
        Rational expected = new Rational(1, 6);
        Rational actual = new Rational(-1, 2)
                .subtract(new Rational(-2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Subtraction -> Subtract a rational number from itself")
    public void arithmeticSubtractionSubtractARationalNumberFromItself() {
        Rational expected = new Rational(0, 1);
        Rational actual = new Rational(1, 2)
                .subtract(new Rational(1, 2));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Multiplication -> Multiply two positive rational numbers")
    public void arithmeticMultiplicationMultiplyTwoPositiveRationalNumbers() {
        Rational expected = new Rational(1, 3);
        Rational actual = new Rational(1, 2)
                .multiply(new Rational(2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Multiplication -> Multiply a negative rational number by "
            + "a positive rational number")
    public void arithmeticMultiplicationMultiplyANegativeRationalNumberByAPositiv() {
        Rational expected = new Rational(-1, 3);
        Rational actual = new Rational(-1, 2)
                .multiply(new Rational(2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Multiplication -> Multiply two negative rational numbers")
    public void arithmeticMultiplicationMultiplyTwoNegativeRationalNumbers() {
        Rational expected = new Rational(1, 3);
        Rational actual = new Rational(-1, 2)
                .multiply(new Rational(-2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Multiplication -> Multiply a rational number by its reciprocal")
    public void arithmeticMultiplicationMultiplyARationalNumberByItsReciprocal() {
        Rational expected = new Rational(1, 1);
        Rational actual = new Rational(1, 2)
                .multiply(new Rational(2, 1));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Multiplication -> Multiply a rational number by 1")
    public void arithmeticMultiplicationMultiplyARationalNumberBy1() {
        Rational expected = new Rational(1, 2);
        Rational actual = new Rational(1, 2)
                .multiply(new Rational(1, 1));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Multiplication -> Multiply a rational number by 0")
    public void arithmeticMultiplicationMultiplyARationalNumberBy0() {
        Rational expected = new Rational(0, 1);
        Rational actual = new Rational(1, 2)
                .multiply(new Rational(0, 1));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Division -> Divide two positive rational numbers")
    public void arithmeticDivisionDivideTwoPositiveRationalNumbers() {
        Rational expected = new Rational(3, 4);
        Rational actual = new Rational(1, 2)
                .divide(new Rational(2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Division -> Divide a positive rational number by a "
            + "negative rational number")
    public void arithmeticDivisionDivideAPositiveRationalNumberByANegativeRationa() {
        Rational expected = new Rational(-3, 4);
        Rational actual = new Rational(1, 2)
                .divide(new Rational(-2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Division -> Divide two negative rational numbers")
    public void arithmeticDivisionDivideTwoNegativeRationalNumbers() {
        Rational expected = new Rational(3, 4);
        Rational actual = new Rational(-1, 2)
                .divide(new Rational(-2, 3));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Division -> Divide a rational number by 1")
    public void arithmeticDivisionDivideARationalNumberBy1() {
        Rational expected = new Rational(1, 2);
        Rational actual = new Rational(1, 2)
                .divide(new Rational(1, 1));
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of a positive rational number")
    public void absoluteValueAbsoluteValueOfAPositiveRationalNumber() {
        Rational expected = new Rational(1, 2);
        Rational actual = new Rational(1, 2).abs();
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of a positive rational number with "
            + "negative numerator and denominator")
    public void absoluteValueAbsoluteValueOfAPositiveRationalNumberWithNegativeNu() {
        Rational expected = new Rational(1, 2);
        Rational actual = new Rational(-1, -2).abs();
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of a negative rational number")
    public void absoluteValueAbsoluteValueOfANegativeRationalNumber() {
        Rational expected = new Rational(1, 2);
        Rational actual = new Rational(-1, 2).abs();
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of a negative rational number with "
            + "negative denominator")
    public void absoluteValueAbsoluteValueOfANegativeRationalNumberWithNegativeDe() {
        Rational expected = new Rational(1, 2);
        Rational actual = new Rational(1, -2).abs();
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of zero")
    public void absoluteValueAbsoluteValueOfZero() {
        Rational expected = new Rational(0, 1);
        Rational actual = new Rational(0, 1).abs();
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of a rational number is reduced to lowest terms")
    public void absoluteValueAbsoluteValueOfARationalNumberIsReducedToLowestTerms() {
        Rational expected = new Rational(1, 2);
        Rational actual = new Rational(2, 4).abs();
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a rational number -> Raise a positive rational "
            + "number to a positive integer power")
    public void exponentiationOfARationalNumberRaiseAPositiveRationalNumberToAPos() {
        Rational expected = new Rational(1, 8);
        Rational actual = new Rational(1, 2).pow(3);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a rational number -> Raise a negative rational "
            + "number to a positive integer power")
    public void exponentiationOfARationalNumberRaiseANegativeRationalNumberToAPos() {
        Rational expected = new Rational(-1, 8);
        Rational actual = new Rational(-1, 2).pow(3);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a rational number -> Raise a positive rational "
            + "number to a negative integer power")
    public void exponentiationOfARationalNumberRaiseAPositiveRationalNumberToANeg() {
        Rational expected = new Rational(25, 9);
        Rational actual = new Rational(3, 5).pow(-2);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a rational number -> Raise a negative rational "
            + "number to an even negative integer power")
    public void exponentiationOfARationalNumberRaiseANegativeRationalNumberToAnEv() {
        Rational expected = new Rational(25, 9);
        Rational actual = new Rational(-3, 5).pow(-2);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a rational number -> Raise a negative rational "
            + "number to an odd negative integer power")
    public void exponentiationOfARationalNumberRaiseANegativeRationalNumberToAnOd() {
        Rational expected = new Rational(-125, 27);
        Rational actual = new Rational(-3, 5).pow(-3);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a rational number -> Raise zero to an integer power")
    public void exponentiationOfARationalNumberRaiseZeroToAnIntegerPower() {
        Rational expected = new Rational(0, 1);
        Rational actual = new Rational(0, 1).pow(5);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a rational number -> Raise one to an integer power")
    public void exponentiationOfARationalNumberRaiseOneToAnIntegerPower() {
        Rational expected = new Rational(1, 1);
        Rational actual = new Rational(1, 1).pow(4);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a rational number -> Raise a positive rational "
            + "number to the power of zero")
    public void exponentiationOfARationalNumberRaiseAPositiveRationalNumberToTheP() {
        Rational expected = new Rational(1, 1);
        Rational actual = new Rational(1, 2).pow(0);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a rational number -> Raise a negative rational "
            + "number to the power of zero")
    public void exponentiationOfARationalNumberRaiseANegativeRationalNumberToTheP() {
        Rational expected = new Rational(1, 1);
        Rational actual = new Rational(-1, 2).pow(0);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a real number to a rational number -> Raise a real "
            + "number to a positive rational number")
    public void exponentiationOfARealNumberToARationalNumberRaiseARealNumberToAPo() {
        double expected = 16.0;
        double actual = new Rational(4, 3).exp(8.0);
        assertDoublesEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a real number to a rational number -> Raise a real "
            + "number to a negative rational number")
    public void exponentiationOfARealNumberToARationalNumberRaiseARealNumberToANe() {
        double expected = 1.0 / 3;
        double actual = new Rational(-1, 2).exp(9.0);
        assertDoublesEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Exponentiation of a real number to a rational number -> Raise a real "
            + "number to a zero rational number")
    public void exponentiationOfARealNumberToARationalNumberRaiseARealNumberToAZe() {
        double expected = 1.0;
        double actual = new Rational(0, 1).exp(2.0);
        assertDoublesEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reduction to lowest terms -> Reduce a positive rational number to lowest terms")
    public void reductionToLowestTermsReduceAPositiveRationalNumberToLowestTerms() {
        Rational expected = new Rational(1, 2);
        Rational actual = new Rational(2, 4);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reduction to lowest terms -> Reduce places the minus sign on the numerator")
    public void reductionToLowestTermsReducePlacesTheMinusSignOnTheNumerator() {
        Rational expected = new Rational(-3, 4);
        Rational actual = new Rational(3, -4);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reduction to lowest terms -> Reduce a negative rational number to lowest terms")
    public void reductionToLowestTermsReduceANegativeRationalNumberToLowestTerms() {
        Rational expected = new Rational(-2, 3);
        Rational actual = new Rational(-4, 6);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reduction to lowest terms -> Reduce a rational number with a negative "
            + "denominator to lowest terms")
    public void reductionToLowestTermsReduceARationalNumberWithANegativeDenominat() {
        Rational expected = new Rational(-1, 3);
        Rational actual = new Rational(3, -9);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reduction to lowest terms -> Reduce zero to lowest terms")
    public void reductionToLowestTermsReduceZeroToLowestTerms() {
        Rational expected = new Rational(0, 1);
        Rational actual = new Rational(0, 6);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reduction to lowest terms -> Reduce an integer to lowest terms")
    public void reductionToLowestTermsReduceAnIntegerToLowestTerms() {
        Rational expected = new Rational(-2, 1);
        Rational actual = new Rational(-14, 7);
        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reduction to lowest terms -> Reduce one to lowest terms")
    public void reductionToLowestTermsReduceOneToLowestTerms() {
        Rational expected = new Rational(1, 1);
        Rational actual = new Rational(13, 13);
        assertThat(actual).isEqualTo(expected);
    }

}
