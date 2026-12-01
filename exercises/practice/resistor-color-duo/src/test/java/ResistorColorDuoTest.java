import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ResistorColorDuoTest {

    @Test
    @DisplayName("Brown and black")
    public void brownAndBlack() {
        assertThat(new ResistorColorDuo().value(new String[]{"brown", "black"}))
                .isEqualTo(10);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Blue and grey")
    public void blueAndGrey() {
        assertThat(new ResistorColorDuo().value(new String[]{"blue", "grey"}))
                .isEqualTo(68);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Yellow and violet")
    public void yellowAndViolet() {
        assertThat(new ResistorColorDuo().value(new String[]{"yellow", "violet"}))
                .isEqualTo(47);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("White and red")
    public void whiteAndRed() {
        assertThat(new ResistorColorDuo().value(new String[]{"white", "red"}))
                .isEqualTo(92);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Orange and orange")
    public void orangeAndOrange() {
        assertThat(new ResistorColorDuo().value(new String[]{"orange", "orange"}))
                .isEqualTo(33);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Ignore additional colors")
    public void ignoreAdditionalColors() {
        assertThat(new ResistorColorDuo().value(new String[]{"green", "brown", "orange"}))
                .isEqualTo(51);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Black and brown, one-digit")
    public void blackAndBrownOneDigit() {
        assertThat(new ResistorColorDuo().value(new String[]{"black", "brown"}))
                .isEqualTo(1);
    }

}
