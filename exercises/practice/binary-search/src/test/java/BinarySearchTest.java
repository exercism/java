import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class BinarySearchTest {

    @Test
    @DisplayName("finds a value in an array with one element")
    public void findsAValueInAnArrayWithOneElement() throws ValueNotFoundException {

        assertThat(new BinarySearch(List.of(6))
                .indexOf(6))
                .isEqualTo(0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("finds a value in the middle of an array")
    public void findsAValueInTheMiddleOfAnArray() throws ValueNotFoundException {

        assertThat(new BinarySearch(List.of(1, 3, 4, 6, 8, 9, 11))
                .indexOf(6))
                .isEqualTo(3);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("finds a value at the beginning of an array")
    public void findsAValueAtTheBeginningOfAnArray() throws ValueNotFoundException {

        assertThat(new BinarySearch(List.of(1, 3, 4, 6, 8, 9, 11))
                .indexOf(1))
                .isEqualTo(0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("finds a value at the end of an array")
    public void findsAValueAtTheEndOfAnArray() throws ValueNotFoundException {

        assertThat(new BinarySearch(List.of(1, 3, 4, 6, 8, 9, 11))
                .indexOf(11))
                .isEqualTo(6);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("finds a value in an array of odd length")
    public void findsAValueInAnArrayOfOddLength() throws ValueNotFoundException {

        assertThat(new BinarySearch(List.of(
                        1,
                        3,
                        5,
                        8,
                        13,
                        21,
                        34,
                        55,
                        89,
                        144,
                        233,
                        377,
                        634
                ))
                .indexOf(144))
                .isEqualTo(9);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("finds a value in an array of even length")
    public void findsAValueInAnArrayOfEvenLength() throws ValueNotFoundException {

        assertThat(new BinarySearch(List.of(
                        1,
                        3,
                        5,
                        8,
                        13,
                        21,
                        34,
                        55,
                        89,
                        144,
                        233,
                        377
                ))
                .indexOf(21))
                .isEqualTo(5);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("identifies that a value is not included in the array")
    public void identifiesThatAValueIsNotIncludedInTheArray() throws ValueNotFoundException {

        assertThatExceptionOfType(ValueNotFoundException.class)
                .isThrownBy(() -> new BinarySearch(List.of(1, 3, 4, 6, 8, 9, 11))
                        .indexOf(7))
                .withMessage("Value not in array");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a value smaller than the array's smallest value is not found")
    public void aValueSmallerThanTheArraySSmallestValueIsNotFound() throws ValueNotFoundException {

        assertThatExceptionOfType(ValueNotFoundException.class)
                .isThrownBy(() -> new BinarySearch(List.of(1, 3, 4, 6, 8, 9, 11))
                        .indexOf(0))
                .withMessage("Value not in array");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a value larger than the array's largest value is not found")
    public void aValueLargerThanTheArraySLargestValueIsNotFound() throws ValueNotFoundException {

        assertThatExceptionOfType(ValueNotFoundException.class)
                .isThrownBy(() -> new BinarySearch(List.of(1, 3, 4, 6, 8, 9, 11))
                        .indexOf(13))
                .withMessage("Value not in array");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("nothing is found in an empty array")
    public void nothingIsFoundInAnEmptyArray() throws ValueNotFoundException {

        assertThatExceptionOfType(ValueNotFoundException.class)
                .isThrownBy(() -> new BinarySearch(List.of())
                        .indexOf(1))
                .withMessage("Value not in array");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("nothing is found when the left and right bounds cross")
    public void nothingIsFoundWhenTheLeftAndRightBoundsCross() throws ValueNotFoundException {

        assertThatExceptionOfType(ValueNotFoundException.class)
                .isThrownBy(() -> new BinarySearch(List.of(1, 2))
                        .indexOf(0))
                .withMessage("Value not in array");

    }

}
