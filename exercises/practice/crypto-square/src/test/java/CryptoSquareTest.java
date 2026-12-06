import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CryptoSquareTest {

    @Test
    @DisplayName("empty plaintext results in an empty ciphertext")
    public void emptyPlaintextResultsInAnEmptyCiphertext() {
        CryptoSquare cryptoSquare = new CryptoSquare("");
        assertThat(cryptoSquare.getCiphertext()).isEqualTo("");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("normalization results in empty plaintext")
    public void normalizationResultsInEmptyPlaintext() {
        CryptoSquare cryptoSquare = new CryptoSquare("... --- ...");
        assertThat(cryptoSquare.getCiphertext()).isEqualTo("");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Lowercase")
    public void lowercase() {
        CryptoSquare cryptoSquare = new CryptoSquare("A");
        assertThat(cryptoSquare.getCiphertext()).isEqualTo("a");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Remove spaces")
    public void removeSpaces() {
        CryptoSquare cryptoSquare = new CryptoSquare("  b ");
        assertThat(cryptoSquare.getCiphertext()).isEqualTo("b");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Remove punctuation")
    public void removePunctuation() {
        CryptoSquare cryptoSquare = new CryptoSquare("@1,%!");
        assertThat(cryptoSquare.getCiphertext()).isEqualTo("1");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("9 character plaintext results in 3 chunks of 3 characters")
    public void test9CharacterPlaintextResultsIn3ChunksOf3Characters() {
        CryptoSquare cryptoSquare = new CryptoSquare("This is fun!");
        assertThat(cryptoSquare.getCiphertext()).isEqualTo("tsf hiu isn");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("8 character plaintext results in 3 chunks, the last one with a trailing space")
    public void test8CharacterPlaintextResultsIn3ChunksTheLastOneWithATrailingSpa() {
        CryptoSquare cryptoSquare = new CryptoSquare("Chill out.");
        assertThat(cryptoSquare.getCiphertext()).isEqualTo("clu hlt io ");
    }

}
