import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RotationalCipherTest {

    @Test
    @DisplayName("rotate a by 0, same output as input")
    public void rotateABy0SameOutputAsInput() {
        assertThat(new RotationalCipher(0).rotate("a"))
                .isEqualTo("a");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rotate a by 1")
    public void rotateABy1() {
        assertThat(new RotationalCipher(1).rotate("a"))
                .isEqualTo("b");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rotate a by 26, same output as input")
    public void rotateABy26SameOutputAsInput() {
        assertThat(new RotationalCipher(26).rotate("a"))
                .isEqualTo("a");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rotate m by 13")
    public void rotateMBy13() {
        assertThat(new RotationalCipher(13).rotate("m"))
                .isEqualTo("z");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rotate n by 13 with wrap around alphabet")
    public void rotateNBy13WithWrapAroundAlphabet() {
        assertThat(new RotationalCipher(13).rotate("n"))
                .isEqualTo("a");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rotate capital letters")
    public void rotateCapitalLetters() {
        assertThat(new RotationalCipher(5).rotate("OMG"))
                .isEqualTo("TRL");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rotate spaces")
    public void rotateSpaces() {
        assertThat(new RotationalCipher(5).rotate("O M G"))
                .isEqualTo("T R L");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rotate numbers")
    public void rotateNumbers() {
        assertThat(new RotationalCipher(4).rotate("Testing 1 2 3 testing"))
                .isEqualTo("Xiwxmrk 1 2 3 xiwxmrk");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rotate punctuation")
    public void rotatePunctuation() {
        assertThat(new RotationalCipher(21).rotate("Let's eat, Grandma!"))
                .isEqualTo("Gzo'n zvo, Bmviyhv!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rotate all letters")
    public void rotateAllLetters() {
        assertThat(new RotationalCipher(13).rotate("The quick brown fox jumps over the lazy dog."))
                .isEqualTo("Gur dhvpx oebja sbk whzcf bire gur ynml qbt.");
    }

}
