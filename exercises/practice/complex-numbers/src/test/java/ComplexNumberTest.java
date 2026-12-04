import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.withPrecision;

public class ComplexNumberTest {

    private static final double DOUBLE_EQUALITY_TOLERANCE = 1e-15;

    private void assertDoublesEqual(double d1, double d2, String numberPart) {
        String errorMessage = "While testing " + numberPart + " part of number";

        assertThat(d1).as(errorMessage).isCloseTo(d2, withPrecision(DOUBLE_EQUALITY_TOLERANCE));
    }

    private void assertComplexNumbersEqual(ComplexNumber c1, ComplexNumber c2) {
        assertDoublesEqual(c1.getReal(), c2.getReal(), "real");
        assertDoublesEqual(c1.getImaginary(), c2.getImaginary(), "imaginary");
    }

    @Test
    @DisplayName("Real part -> Real part of a purely real number")
    public void realPartRealPartOfAPurelyRealNumber() {
        double expected = 1.0;
        double actual = new ComplexNumber(1.0, 0.0).getReal();
        assertDoublesEqual(expected, actual, "real");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Real part -> Real part of a purely imaginary number")
    public void realPartRealPartOfAPurelyImaginaryNumber() {
        double expected = 0.0;
        double actual = new ComplexNumber(0.0, 1.0).getReal();
        assertDoublesEqual(expected, actual, "real");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Real part -> Real part of a number with real and imaginary part")
    public void realPartRealPartOfANumberWithRealAndImaginaryPart() {
        double expected = 1.0;
        double actual = new ComplexNumber(1.0, 2.0).getReal();
        assertDoublesEqual(expected, actual, "real");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Imaginary part -> Imaginary part of a purely real number")
    public void imaginaryPartImaginaryPartOfAPurelyRealNumber() {
        double expected = 0.0;
        double actual = new ComplexNumber(1.0, 0.0).getImaginary();
        assertDoublesEqual(expected, actual, "imaginary");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Imaginary part -> Imaginary part of a purely imaginary number")
    public void imaginaryPartImaginaryPartOfAPurelyImaginaryNumber() {
        double expected = 1.0;
        double actual = new ComplexNumber(0.0, 1.0).getImaginary();
        assertDoublesEqual(expected, actual, "imaginary");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Imaginary part -> Imaginary part of a number with real and imaginary part")
    public void imaginaryPartImaginaryPartOfANumberWithRealAndImaginaryPart() {
        double expected = 2.0;
        double actual = new ComplexNumber(1.0, 2.0).getImaginary();
        assertDoublesEqual(expected, actual, "imaginary");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Imaginary unit")
    public void imaginaryUnit() {
        ComplexNumber expected = new ComplexNumber(-1.0, 0.0);
        ComplexNumber actual = new ComplexNumber(0.0, 1.0).multiply(new ComplexNumber(0.0, 1.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Addition -> Add purely real numbers")
    public void arithmeticAdditionAddPurelyRealNumbers() {
        ComplexNumber expected = new ComplexNumber(3.0, 0.0);
        ComplexNumber actual = new ComplexNumber(1.0, 0.0).add(new ComplexNumber(2.0, 0.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Addition -> Add purely imaginary numbers")
    public void arithmeticAdditionAddPurelyImaginaryNumbers() {
        ComplexNumber expected = new ComplexNumber(0.0, 3.0);
        ComplexNumber actual = new ComplexNumber(0.0, 1.0).add(new ComplexNumber(0.0, 2.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Addition -> Add numbers with real and imaginary part")
    public void arithmeticAdditionAddNumbersWithRealAndImaginaryPart() {
        ComplexNumber expected = new ComplexNumber(4.0, 6.0);
        ComplexNumber actual = new ComplexNumber(1.0, 2.0).add(new ComplexNumber(3.0, 4.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Subtraction -> Subtract purely real numbers")
    public void arithmeticSubtractionSubtractPurelyRealNumbers() {
        ComplexNumber expected = new ComplexNumber(-1.0, 0.0);
        ComplexNumber actual = new ComplexNumber(1.0, 0.0).subtract(new ComplexNumber(2.0, 0.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Subtraction -> Subtract purely imaginary numbers")
    public void arithmeticSubtractionSubtractPurelyImaginaryNumbers() {
        ComplexNumber expected = new ComplexNumber(0.0, -1.0);
        ComplexNumber actual = new ComplexNumber(0.0, 1.0).subtract(new ComplexNumber(0.0, 2.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Subtraction -> Subtract numbers with real and imaginary part")
    public void arithmeticSubtractionSubtractNumbersWithRealAndImaginaryPart() {
        ComplexNumber expected = new ComplexNumber(-2.0, -2.0);
        ComplexNumber actual = new ComplexNumber(1.0, 2.0).subtract(new ComplexNumber(3.0, 4.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Multiplication -> Multiply purely real numbers")
    public void arithmeticMultiplicationMultiplyPurelyRealNumbers() {
        ComplexNumber expected = new ComplexNumber(2.0, 0.0);
        ComplexNumber actual = new ComplexNumber(1.0, 0.0).multiply(new ComplexNumber(2.0, 0.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Multiplication -> Multiply purely imaginary numbers")
    public void arithmeticMultiplicationMultiplyPurelyImaginaryNumbers() {
        ComplexNumber expected = new ComplexNumber(-2.0, 0.0);
        ComplexNumber actual = new ComplexNumber(0.0, 1.0).multiply(new ComplexNumber(0.0, 2.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Multiplication -> Multiply numbers with real and imaginary part")
    public void arithmeticMultiplicationMultiplyNumbersWithRealAndImaginaryPart() {
        ComplexNumber expected = new ComplexNumber(-5.0, 10.0);
        ComplexNumber actual = new ComplexNumber(1.0, 2.0).multiply(new ComplexNumber(3.0, 4.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Division -> Divide purely real numbers")
    public void arithmeticDivisionDividePurelyRealNumbers() {
        ComplexNumber expected = new ComplexNumber(0.5, 0.0);
        ComplexNumber actual = new ComplexNumber(1.0, 0.0).divide(new ComplexNumber(2.0, 0.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Division -> Divide purely imaginary numbers")
    public void arithmeticDivisionDividePurelyImaginaryNumbers() {
        ComplexNumber expected = new ComplexNumber(0.5, 0.0);
        ComplexNumber actual = new ComplexNumber(0.0, 1.0).divide(new ComplexNumber(0.0, 2.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Arithmetic -> Division -> Divide numbers with real and imaginary part")
    public void arithmeticDivisionDivideNumbersWithRealAndImaginaryPart() {
        ComplexNumber expected = new ComplexNumber(0.44, 0.08);
        ComplexNumber actual = new ComplexNumber(1.0, 2.0).divide(new ComplexNumber(3.0, 4.0));
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of a positive purely real number")
    public void absoluteValueAbsoluteValueOfAPositivePurelyRealNumber() {
        double expected = 5.0;
        double actual = new ComplexNumber(5.0, 0.0).abs();
        assertDoublesEqual(expected, actual, "real");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of a negative purely real number")
    public void absoluteValueAbsoluteValueOfANegativePurelyRealNumber() {
        double expected = 5.0;
        double actual = new ComplexNumber(-5.0, 0.0).abs();
        assertDoublesEqual(expected, actual, "real");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of a purely imaginary number with "
            + "positive imaginary part")
    public void absoluteValueAbsoluteValueOfAPurelyImaginaryNumberWithPositiveIma() {
        double expected = 5.0;
        double actual = new ComplexNumber(0.0, 5.0).abs();
        assertDoublesEqual(expected, actual, "real");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of a purely imaginary number with "
            + "negative imaginary part")
    public void absoluteValueAbsoluteValueOfAPurelyImaginaryNumberWithNegativeIma() {
        double expected = 5.0;
        double actual = new ComplexNumber(0.0, -5.0).abs();
        assertDoublesEqual(expected, actual, "real");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Absolute value -> Absolute value of a number with real and imaginary part")
    public void absoluteValueAbsoluteValueOfANumberWithRealAndImaginaryPart() {
        double expected = 5.0;
        double actual = new ComplexNumber(3.0, 4.0).abs();
        assertDoublesEqual(expected, actual, "real");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex conjugate -> Conjugate a purely real number")
    public void complexConjugateConjugateAPurelyRealNumber() {
        ComplexNumber expected = new ComplexNumber(5.0, 0.0);
        ComplexNumber actual = new ComplexNumber(5.0, 0.0).conjugate();
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex conjugate -> Conjugate a purely imaginary number")
    public void complexConjugateConjugateAPurelyImaginaryNumber() {
        ComplexNumber expected = new ComplexNumber(0.0, -5.0);
        ComplexNumber actual = new ComplexNumber(0.0, 5.0).conjugate();
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex conjugate -> Conjugate a number with real and imaginary part")
    public void complexConjugateConjugateANumberWithRealAndImaginaryPart() {
        ComplexNumber expected = new ComplexNumber(1.0, -1.0);
        ComplexNumber actual = new ComplexNumber(1.0, 1.0).conjugate();
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex exponential function -> Euler's identity/formula")
    public void complexExponentialFunctionEulerSIdentityFormula() {
        ComplexNumber expected = new ComplexNumber(-1.0, 0.0);
        ComplexNumber actual = new ComplexNumber(0.0, Math.PI).exponentialOf();
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex exponential function -> Exponential of 0")
    public void complexExponentialFunctionExponentialOf0() {
        ComplexNumber expected = new ComplexNumber(1.0, 0.0);
        ComplexNumber actual = new ComplexNumber(0.0, 0.0).exponentialOf();
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex exponential function -> Exponential of a purely real number")
    public void complexExponentialFunctionExponentialOfAPurelyRealNumber() {
        ComplexNumber expected = new ComplexNumber(Math.E, 0.0);
        ComplexNumber actual = new ComplexNumber(1.0, 0.0).exponentialOf();
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex exponential function -> Exponential of a number with real and imaginary part")
    public void complexExponentialFunctionExponentialOfANumberWithRealAndImaginar() {
        ComplexNumber expected = new ComplexNumber(-2.0, 0.0);
        ComplexNumber actual = new ComplexNumber(Math.log(2.0), Math.PI).exponentialOf();
        assertComplexNumbersEqual(expected, actual);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex exponential function -> Exponential resulting in a number with "
            + "real and imaginary part")
    public void complexExponentialFunctionExponentialResultingInANumberWithRealAn() {
        ComplexNumber expected = new ComplexNumber(1.0, 1.0);
        ComplexNumber actual = new ComplexNumber(Math.log(2.0) / 2, Math.PI / 4).exponentialOf();
        assertComplexNumbersEqual(expected, actual);
    }

}
