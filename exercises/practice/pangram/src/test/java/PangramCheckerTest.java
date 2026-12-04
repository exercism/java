import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class PangramCheckerTest {

    @Test
    @DisplayName("empty sentence")
    public void emptySentence() {
        assertThat(new PangramChecker().isPangram(""))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("perfect lower case")
    public void perfectLowerCase() {
        assertThat(new PangramChecker().isPangram("abcdefghijklmnopqrstuvwxyz"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("only lower case")
    public void onlyLowerCase() {
        assertThat(new PangramChecker().isPangram("the quick brown fox jumps over the lazy dog"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("missing the letter 'x'")
    public void missingTheLetterX() {
        assertThat(new PangramChecker().isPangram("a quick movement of the enemy will jeopardize five gunboats"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("missing the letter 'h'")
    public void missingTheLetterH() {
        assertThat(new PangramChecker().isPangram("five boxing wizards jump quickly at it"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with underscores")
    public void withUnderscores() {
        assertThat(new PangramChecker().isPangram("the_quick_brown_fox_jumps_over_the_lazy_dog"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with numbers")
    public void withNumbers() {
        assertThat(new PangramChecker().isPangram("the 1 quick brown fox jumps over the 2 lazy dogs"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("missing letters replaced by numbers")
    public void missingLettersReplacedByNumbers() {
        assertThat(new PangramChecker().isPangram("7h3 qu1ck brown fox jumps ov3r 7h3 lazy dog"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("mixed case and punctuation")
    public void mixedCaseAndPunctuation() {
        assertThat(new PangramChecker().isPangram("\"Five quacking Zephyrs jolt my wax bed.\""))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a-m and A-M are 26 different characters but not a pangram")
    public void aMAndAMAre26DifferentCharactersButNotAPangram() {
        assertThat(new PangramChecker().isPangram("abcdefghijklm ABCDEFGHIJKLM"))
                .isFalse();
    }

}
