import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ResistorColorTest {

    @Test
    @DisplayName("Color codes -> Black")
    public void colorCodesBlack() {
        assertThat(new ResistorColor().colorCode("black"))
                .isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Color codes -> White")
    public void colorCodesWhite() {
        assertThat(new ResistorColor().colorCode("white"))
                .isEqualTo(9);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Color codes -> Orange")
    public void colorCodesOrange() {
        assertThat(new ResistorColor().colorCode("orange"))
                .isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Colors")
    public void colors() {
        assertThat(new ResistorColor().colors())
                .containsExactly(
                        "black",
                        "brown",
                        "red",
                        "orange",
                        "yellow",
                        "green",
                        "blue",
                        "violet",
                        "grey",
                        "white");
    }

}
