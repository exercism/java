import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class TriangleTest {

    @Test
    @DisplayName("equilateral triangle -> all sides are equal")
    public void equilateralTriangleAllSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(2, 2, 2).isEquilateral())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("equilateral triangle -> any side is unequal")
    public void equilateralTriangleAnySideIsUnequal() throws TriangleException {
        assertThat(new Triangle(2, 3, 2).isEquilateral())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("equilateral triangle -> no sides are equal")
    public void equilateralTriangleNoSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(5, 4, 6).isEquilateral())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("equilateral triangle -> all zero sides is not a triangle")
    public void equilateralTriangleAllZeroSidesIsNotATriangle() throws TriangleException {
        assertThatExceptionOfType(TriangleException.class)
                .isThrownBy(() -> new Triangle(0, 0, 0));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("equilateral triangle -> sides may be floats")
    public void equilateralTriangleSidesMayBeFloats() throws TriangleException {
        assertThat(new Triangle(0.5, 0.5, 0.5).isEquilateral())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isosceles triangle -> last two sides are equal")
    public void isoscelesTriangleLastTwoSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(3, 4, 4).isIsosceles())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isosceles triangle -> first two sides are equal")
    public void isoscelesTriangleFirstTwoSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(4, 4, 3).isIsosceles())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isosceles triangle -> first and last sides are equal")
    public void isoscelesTriangleFirstAndLastSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(4, 3, 4).isIsosceles())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isosceles triangle -> equilateral triangles are also isosceles")
    public void isoscelesTriangleEquilateralTrianglesAreAlsoIsosceles() throws TriangleException {
        assertThat(new Triangle(4, 4, 4).isIsosceles())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isosceles triangle -> no sides are equal")
    public void isoscelesTriangleNoSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(2, 3, 4).isIsosceles())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isosceles triangle -> first triangle inequality violation")
    public void isoscelesTriangleFirstTriangleInequalityViolation() throws TriangleException {
        assertThatExceptionOfType(TriangleException.class)
                .isThrownBy(() -> new Triangle(1, 1, 3));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isosceles triangle -> second triangle inequality violation")
    public void isoscelesTriangleSecondTriangleInequalityViolation() throws TriangleException {
        assertThatExceptionOfType(TriangleException.class)
                .isThrownBy(() -> new Triangle(1, 3, 1));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isosceles triangle -> third triangle inequality violation")
    public void isoscelesTriangleThirdTriangleInequalityViolation() throws TriangleException {
        assertThatExceptionOfType(TriangleException.class)
                .isThrownBy(() -> new Triangle(3, 1, 1));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isosceles triangle -> sides may be floats")
    public void isoscelesTriangleSidesMayBeFloats() throws TriangleException {
        assertThat(new Triangle(0.5, 0.4, 0.5).isIsosceles())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("scalene triangle -> no sides are equal")
    public void scaleneTriangleNoSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(5, 4, 6).isScalene())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("scalene triangle -> all sides are equal")
    public void scaleneTriangleAllSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(4, 4, 4).isScalene())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("scalene triangle -> first and second sides are equal")
    public void scaleneTriangleFirstAndSecondSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(4, 4, 3).isScalene())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("scalene triangle -> first and third sides are equal")
    public void scaleneTriangleFirstAndThirdSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(3, 4, 3).isScalene())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("scalene triangle -> second and third sides are equal")
    public void scaleneTriangleSecondAndThirdSidesAreEqual() throws TriangleException {
        assertThat(new Triangle(4, 3, 3).isScalene())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("scalene triangle -> may not violate triangle inequality")
    public void scaleneTriangleMayNotViolateTriangleInequality() throws TriangleException {
        assertThatExceptionOfType(TriangleException.class)
                .isThrownBy(() -> new Triangle(7, 3, 2));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("scalene triangle -> sides may be floats")
    public void scaleneTriangleSidesMayBeFloats() throws TriangleException {
        assertThat(new Triangle(0.5, 0.4, 0.6).isScalene())
                .isTrue();
    }

}
