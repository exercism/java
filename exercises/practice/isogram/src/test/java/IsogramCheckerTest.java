import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class IsogramCheckerTest {

    @Test
    @DisplayName("empty string")
    public void emptyString() {
        assertThat(new IsogramChecker().isIsogram(""))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isogram with only lower case characters")
    public void isogramWithOnlyLowerCaseCharacters() {
        assertThat(new IsogramChecker().isIsogram("isogram"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("word with one duplicated character")
    public void wordWithOneDuplicatedCharacter() {
        assertThat(new IsogramChecker().isIsogram("eleven"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("word with one duplicated character from the end of the alphabet")
    public void wordWithOneDuplicatedCharacterFromTheEndOfTheAlphabet() {
        assertThat(new IsogramChecker().isIsogram("zzyzx"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("longest reported english isogram")
    public void longestReportedEnglishIsogram() {
        assertThat(new IsogramChecker().isIsogram("subdermatoglyphic"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("word with duplicated character in mixed case")
    public void wordWithDuplicatedCharacterInMixedCase() {
        assertThat(new IsogramChecker().isIsogram("Alphabet"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("word with duplicated character in mixed case, lowercase first")
    public void wordWithDuplicatedCharacterInMixedCaseLowercaseFirst() {
        assertThat(new IsogramChecker().isIsogram("alphAbet"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("hypothetical isogrammic word with hyphen")
    public void hypotheticalIsogrammicWordWithHyphen() {
        assertThat(new IsogramChecker().isIsogram("thumbscrew-japingly"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("hypothetical word with duplicated character following hyphen")
    public void hypotheticalWordWithDuplicatedCharacterFollowingHyphen() {
        assertThat(new IsogramChecker().isIsogram("thumbscrew-jappingly"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("isogram with duplicated hyphen")
    public void isogramWithDuplicatedHyphen() {
        assertThat(new IsogramChecker().isIsogram("six-year-old"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("made-up name that is an isogram")
    public void madeUpNameThatIsAnIsogram() {
        assertThat(new IsogramChecker().isIsogram("Emily Jung Schwartzkopf"))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("duplicated character in the middle")
    public void duplicatedCharacterInTheMiddle() {
        assertThat(new IsogramChecker().isIsogram("accentor"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("same first and last characters")
    public void sameFirstAndLastCharacters() {
        assertThat(new IsogramChecker().isIsogram("angola"))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("word with duplicated character and with two hyphens")
    public void wordWithDuplicatedCharacterAndWithTwoHyphens() {
        assertThat(new IsogramChecker().isIsogram("up-to-date"))
                .isFalse();
    }

}
