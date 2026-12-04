import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class MicroBlogTest {

    @Test
    @DisplayName("English language short")
    public void englishLanguageShort() {
        assertThat(new MicroBlog().truncate("Hi"))
                .isEqualTo("Hi");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("English language long")
    public void englishLanguageLong() {
        assertThat(new MicroBlog().truncate("Hello there"))
                .isEqualTo("Hello");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("German language short (broth)")
    public void germanLanguageShortBroth() {
        assertThat(new MicroBlog().truncate("brühe"))
                .isEqualTo("brühe");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("German language long (bear carpet → beards)")
    public void germanLanguageLongBearCarpetBeards() {
        assertThat(new MicroBlog().truncate("Bärteppich"))
                .isEqualTo("Bärte");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Bulgarian language short (good)")
    public void bulgarianLanguageShortGood() {
        assertThat(new MicroBlog().truncate("Добър"))
                .isEqualTo("Добър");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Greek language short (health)")
    public void greekLanguageShortHealth() {
        assertThat(new MicroBlog().truncate("υγειά"))
                .isEqualTo("υγειά");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Maths short")
    public void mathsShort() {
        assertThat(new MicroBlog().truncate("a=πr²"))
                .isEqualTo("a=πr²");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Maths long")
    public void mathsLong() {
        assertThat(new MicroBlog().truncate("∅⊊ℕ⊊ℤ⊊ℚ⊊ℝ⊊ℂ"))
                .isEqualTo("∅⊊ℕ⊊ℤ");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("English and emoji short")
    public void englishAndEmojiShort() {
        assertThat(new MicroBlog().truncate("Fly 🛫"))
                .isEqualTo("Fly 🛫");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Emoji short")
    public void emojiShort() {
        assertThat(new MicroBlog().truncate("💇"))
                .isEqualTo("💇");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Emoji long")
    public void emojiLong() {
        assertThat(new MicroBlog().truncate("❄🌡🤧🤒🏥🕰😀"))
                .isEqualTo("❄🌡🤧🤒🏥");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Royal Flush?")
    public void royalFlush() {
        assertThat(new MicroBlog().truncate("🃎🂸🃅🃋🃍🃁🃊"))
                .isEqualTo("🃎🂸🃅🃋🃍");
    }

}
