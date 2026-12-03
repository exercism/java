import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class AffineCipherTest {

    private AffineCipher affineCipher;

    @BeforeEach
    public void setUp() {
        affineCipher = new AffineCipher();
    }

    @Test
    @DisplayName("encode -> encode yes")
    public void encodeEncodeYes() {

        assertThat(affineCipher.encode(
                "yes", 5, 7))
                .isEqualTo("xbt");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode no")
    public void encodeEncodeNo() {

        assertThat(affineCipher.encode(
                "no", 15, 18))
                .isEqualTo("fu");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode OMG")
    public void encodeEncodeOmg() {

        assertThat(affineCipher.encode(
                "OMG", 21, 3))
                .isEqualTo("lvz");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode O M G")
    public void encodeEncodeOMG() {

        assertThat(affineCipher.encode(
                "O M G", 25, 47))
                .isEqualTo("hjp");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode mindblowingly")
    public void encodeEncodeMindblowingly() {

        assertThat(affineCipher.encode(
                "mindblowingly", 11, 15))
                .isEqualTo("rzcwa gnxzc dgt");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode numbers")
    public void encodeEncodeNumbers() {

        assertThat(affineCipher.encode(
                "Testing,1 2 3, testing.", 3, 4))
                .isEqualTo("jqgjc rw123 jqgjc rw");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode deep thought")
    public void encodeEncodeDeepThought() {

        assertThat(affineCipher.encode(
                "Truth is fiction.", 5, 17))
                .isEqualTo("iynia fdqfb ifje");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode all the letters")
    public void encodeEncodeAllTheLetters() {

        assertThat(affineCipher.encode(
                "The quick brown fox jumps over the lazy dog.", 17, 33))
                .isEqualTo("swxtj npvyk lruol iejdc blaxk swxmh qzglf");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode with a not coprime to m")
    public void encodeEncodeWithANotCoprimeToM() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> affineCipher.encode(
                        "This is a test.", 6, 17))
                .withMessage("Error: keyA and alphabet size must be coprime.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode exercism")
    public void decodeDecodeExercism() {

        assertThat(affineCipher.decode(
                "tytgn fjr", 3, 7))
                .isEqualTo("exercism");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode a sentence")
    public void decodeDecodeASentence() {

        assertThat(affineCipher.decode(
                "qdwju nqcro muwhn odqun oppmd aunwd o", 19, 16))
                .isEqualTo("anobstacleisoftenasteppingstone");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode numbers")
    public void decodeDecodeNumbers() {

        assertThat(affineCipher.decode(
                "odpoz ub123 odpoz ub", 25, 7))
                .isEqualTo("testing123testing");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode all the letters")
    public void decodeDecodeAllTheLetters() {

        assertThat(affineCipher.decode(
                "swxtj npvyk lruol iejdc blaxk swxmh qzglf", 17, 33))
                .isEqualTo("thequickbrownfoxjumpsoverthelazydog");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode with no spaces in input")
    public void decodeDecodeWithNoSpacesInInput() {

        assertThat(affineCipher.decode(
                "swxtjnpvyklruoliejdcblaxkswxmhqzglf", 17, 33))
                .isEqualTo("thequickbrownfoxjumpsoverthelazydog");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode with too many spaces")
    public void decodeDecodeWithTooManySpaces() {

        assertThat(affineCipher.decode(
                "vszzm    cly   yd cg    qdp", 15, 16))
                .isEqualTo("jollygreengiant");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode with a not coprime to m")
    public void decodeDecodeWithANotCoprimeToM() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> affineCipher.decode(
                        "Test", 13, 5))
                .withMessage("Error: keyA and alphabet size must be coprime.");

    }

}
