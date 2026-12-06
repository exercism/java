import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ScrabbleScoreTest {

    @Test
    @DisplayName("lowercase letter")
    public void lowercaseLetter() {
        assertThat(new Scrabble("a").getScore())
                .isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("uppercase letter")
    public void uppercaseLetter() {
        assertThat(new Scrabble("A").getScore())
                .isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("valuable letter")
    public void valuableLetter() {
        assertThat(new Scrabble("f").getScore())
                .isEqualTo(4);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("short word")
    public void shortWord() {
        assertThat(new Scrabble("at").getScore())
                .isEqualTo(2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("short, valuable word")
    public void shortValuableWord() {
        assertThat(new Scrabble("zoo").getScore())
                .isEqualTo(12);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("medium word")
    public void mediumWord() {
        assertThat(new Scrabble("street").getScore())
                .isEqualTo(6);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("medium, valuable word")
    public void mediumValuableWord() {
        assertThat(new Scrabble("quirky").getScore())
                .isEqualTo(22);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("long, mixed-case word")
    public void longMixedCaseWord() {
        assertThat(new Scrabble("OxyphenButazone").getScore())
                .isEqualTo(41);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("english-like word")
    public void englishLikeWord() {
        assertThat(new Scrabble("pinata").getScore())
                .isEqualTo(8);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("empty input")
    public void emptyInput() {
        assertThat(new Scrabble("").getScore())
                .isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("entire alphabet available")
    public void entireAlphabetAvailable() {
        assertThat(new Scrabble("abcdefghijklmnopqrstuvwxyz").getScore())
                .isEqualTo(87);
    }

}
