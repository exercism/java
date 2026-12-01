import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class SeriesTest {

    @Test
    @DisplayName("slices of one from one")
    public void slicesOfOneFromOne() {
        assertThat(new Series("1").slices(1))
                .isEqualTo(List.of("1"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("slices of one from two")
    public void slicesOfOneFromTwo() {
        assertThat(new Series("12").slices(1))
                .isEqualTo(List.of("1", "2"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("slices of two")
    public void slicesOfTwo() {
        assertThat(new Series("35").slices(2))
                .isEqualTo(List.of("35"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("slices of two overlap")
    public void slicesOfTwoOverlap() {
        assertThat(new Series("9142").slices(2))
                .isEqualTo(List.of("91", "14", "42"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("slices can include duplicates")
    public void slicesCanIncludeDuplicates() {
        assertThat(new Series("777777").slices(3))
                .isEqualTo(List.of("777", "777", "777", "777"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("slices of a long series")
    public void slicesOfALongSeries() {
        assertThat(new Series("918493904243").slices(5))
                .isEqualTo(List.of(
                        "91849",
                        "18493",
                        "84939",
                        "49390",
                        "93904",
                        "39042",
                        "90424",
                        "04243"
                ));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("slice length is too large")
    public void sliceLengthIsTooLarge() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Series("12345").slices(6))
                .withMessage("slice length cannot be greater than series length");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("slice length is way too large")
    public void sliceLengthIsWayTooLarge() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Series("12345").slices(42))
                .withMessage("slice length cannot be greater than series length");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("slice length cannot be zero")
    public void sliceLengthCannotBeZero() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Series("12345").slices(0))
                .withMessage("slice length cannot be negative or zero");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("slice length cannot be negative")
    public void sliceLengthCannotBeNegative() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Series("123").slices(-1))
                .withMessage("slice length cannot be negative or zero");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("empty series is invalid")
    public void emptySeriesIsInvalid() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Series(""))
                .withMessage("series cannot be empty");
    }

}
