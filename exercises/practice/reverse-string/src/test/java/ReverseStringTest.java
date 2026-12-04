import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ReverseStringTest {

    @Test
    @DisplayName("an empty string")
    public void anEmptyString() {
        assertThat(new ReverseString().reverse(""))
                .isEqualTo("");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a word")
    public void aWord() {
        assertThat(new ReverseString().reverse("robot"))
                .isEqualTo("tobor");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a capitalized word")
    public void aCapitalizedWord() {
        assertThat(new ReverseString().reverse("Ramen"))
                .isEqualTo("nemaR");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a sentence with punctuation")
    public void aSentenceWithPunctuation() {
        assertThat(new ReverseString().reverse("I'm hungry!"))
                .isEqualTo("!yrgnuh m'I");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a palindrome")
    public void aPalindrome() {
        assertThat(new ReverseString().reverse("racecar"))
                .isEqualTo("racecar");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("an even-sized word")
    public void anEvenSizedWord() {
        assertThat(new ReverseString().reverse("drawer"))
                .isEqualTo("reward");
    }

}
