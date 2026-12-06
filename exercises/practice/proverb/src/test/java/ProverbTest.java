import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ProverbTest {

    @Test
    @DisplayName("zero pieces")
    public void zeroPieces() {
        assertThat(new Proverb(new String[]{}).recite())
                .isEqualTo("");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one piece")
    public void onePiece() {
        assertThat(new Proverb(new String[]{"nail"}).recite())
                .isEqualTo("And all for the want of a nail.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two pieces")
    public void twoPieces() {
        assertThat(new Proverb(new String[]{"nail", "shoe"}).recite())
                .isEqualTo("For want of a nail the shoe was lost.\n"
                        + "And all for the want of a nail.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("three pieces")
    public void threePieces() {
        assertThat(new Proverb(new String[]{"nail", "shoe", "horse"}).recite())
                .isEqualTo("For want of a nail the shoe was lost.\n"
                        + "For want of a shoe the horse was lost.\n"
                        + "And all for the want of a nail.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full proverb")
    public void fullProverb() {
        assertThat(new Proverb(new String[]{
            "nail",
            "shoe",
            "horse",
            "rider",
            "message",
            "battle",
            "kingdom"
        }).recite())
                .isEqualTo("For want of a nail the shoe was lost.\n"
                        + "For want of a shoe the horse was lost.\n"
                        + "For want of a horse the rider was lost.\n"
                        + "For want of a rider the message was lost.\n"
                        + "For want of a message the battle was lost.\n"
                        + "For want of a battle the kingdom was lost.\n"
                        + "And all for the want of a nail.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("four pieces modernized")
    public void fourPiecesModernized() {
        assertThat(new Proverb(new String[]{"pin", "gun", "soldier", "battle"}).recite())
                .isEqualTo("For want of a pin the gun was lost.\n"
                        + "For want of a gun the soldier was lost.\n"
                        + "For want of a soldier the battle was lost.\n"
                        + "And all for the want of a pin.");
    }

}
