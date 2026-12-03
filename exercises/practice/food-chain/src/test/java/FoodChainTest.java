import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class FoodChainTest {

    private FoodChain foodChain;

    @BeforeEach
    public void setUp() {
        foodChain = new FoodChain();
    }

    @Test
    @DisplayName("fly")
    public void fly() {

        assertThat(foodChain.verse(1))
                .isEqualTo("I know an old lady who swallowed a fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("spider")
    public void spider() {

        assertThat(foodChain.verse(2))
                .isEqualTo("I know an old lady who swallowed a spider."
                        + "\n"
                        + "It wriggled and jiggled and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("bird")
    public void bird() {

        assertThat(foodChain.verse(3))
                .isEqualTo("I know an old lady who swallowed a bird."
                        + "\n"
                        + "How absurd to swallow a bird!"
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("cat")
    public void cat() {

        assertThat(foodChain.verse(4))
                .isEqualTo("I know an old lady who swallowed a cat."
                        + "\n"
                        + "Imagine that, to swallow a cat!"
                        + "\n"
                        + "She swallowed the cat to catch the bird."
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("dog")
    public void dog() {

        assertThat(foodChain.verse(5))
                .isEqualTo("I know an old lady who swallowed a dog."
                        + "\n"
                        + "What a hog, to swallow a dog!"
                        + "\n"
                        + "She swallowed the dog to catch the cat."
                        + "\n"
                        + "She swallowed the cat to catch the bird."
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("goat")
    public void goat() {

        assertThat(foodChain.verse(6))
                .isEqualTo("I know an old lady who swallowed a goat."
                        + "\n"
                        + "Just opened her throat and swallowed a goat!"
                        + "\n"
                        + "She swallowed the goat to catch the dog."
                        + "\n"
                        + "She swallowed the dog to catch the cat."
                        + "\n"
                        + "She swallowed the cat to catch the bird."
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("cow")
    public void cow() {

        assertThat(foodChain.verse(7))
                .isEqualTo("I know an old lady who swallowed a cow."
                        + "\n"
                        + "I don't know how she swallowed a cow!"
                        + "\n"
                        + "She swallowed the cow to catch the goat."
                        + "\n"
                        + "She swallowed the goat to catch the dog."
                        + "\n"
                        + "She swallowed the dog to catch the cat."
                        + "\n"
                        + "She swallowed the cat to catch the bird."
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("horse")
    public void horse() {

        assertThat(foodChain.verse(8))
                .isEqualTo("I know an old lady who swallowed a horse."
                        + "\n"
                        + "She's dead, of course!");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple verses")
    public void multipleVerses() {

        assertThat(foodChain.verses(1, 3))
                .isEqualTo("I know an old lady who swallowed a fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die."
                        + "\n"
                        + ""
                        + "\n"
                        + "I know an old lady who swallowed a spider."
                        + "\n"
                        + "It wriggled and jiggled and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die."
                        + "\n"
                        + ""
                        + "\n"
                        + "I know an old lady who swallowed a bird."
                        + "\n"
                        + "How absurd to swallow a bird!"
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full song")
    public void fullSong() {

        assertThat(foodChain.verses(1, 8))
                .isEqualTo("I know an old lady who swallowed a fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die."
                        + "\n"
                        + ""
                        + "\n"
                        + "I know an old lady who swallowed a spider."
                        + "\n"
                        + "It wriggled and jiggled and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die."
                        + "\n"
                        + ""
                        + "\n"
                        + "I know an old lady who swallowed a bird."
                        + "\n"
                        + "How absurd to swallow a bird!"
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die."
                        + "\n"
                        + ""
                        + "\n"
                        + "I know an old lady who swallowed a cat."
                        + "\n"
                        + "Imagine that, to swallow a cat!"
                        + "\n"
                        + "She swallowed the cat to catch the bird."
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die."
                        + "\n"
                        + ""
                        + "\n"
                        + "I know an old lady who swallowed a dog."
                        + "\n"
                        + "What a hog, to swallow a dog!"
                        + "\n"
                        + "She swallowed the dog to catch the cat."
                        + "\n"
                        + "She swallowed the cat to catch the bird."
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die."
                        + "\n"
                        + ""
                        + "\n"
                        + "I know an old lady who swallowed a goat."
                        + "\n"
                        + "Just opened her throat and swallowed a goat!"
                        + "\n"
                        + "She swallowed the goat to catch the dog."
                        + "\n"
                        + "She swallowed the dog to catch the cat."
                        + "\n"
                        + "She swallowed the cat to catch the bird."
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die."
                        + "\n"
                        + ""
                        + "\n"
                        + "I know an old lady who swallowed a cow."
                        + "\n"
                        + "I don't know how she swallowed a cow!"
                        + "\n"
                        + "She swallowed the cow to catch the goat."
                        + "\n"
                        + "She swallowed the goat to catch the dog."
                        + "\n"
                        + "She swallowed the dog to catch the cat."
                        + "\n"
                        + "She swallowed the cat to catch the bird."
                        + "\n"
                        + "She swallowed the bird to catch the spider that wriggled and jiggled "
                          + "and tickled inside her."
                        + "\n"
                        + "She swallowed the spider to catch the fly."
                        + "\n"
                        + "I don't know why she swallowed the fly. Perhaps she'll die."
                        + "\n"
                        + ""
                        + "\n"
                        + "I know an old lady who swallowed a horse."
                        + "\n"
                        + "She's dead, of course!");

    }

}
