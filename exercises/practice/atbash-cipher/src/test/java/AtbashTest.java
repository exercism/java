import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class AtbashTest {

    @Test
    @DisplayName("encode -> encode yes")
    public void encodeEncodeYes() {
        assertThat(new Atbash().encode("yes"))
                .isEqualTo("bvh");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode no")
    public void encodeEncodeNo() {
        assertThat(new Atbash().encode("no"))
                .isEqualTo("ml");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode OMG")
    public void encodeEncodeOmg() {
        assertThat(new Atbash().encode("OMG"))
                .isEqualTo("lnt");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode spaces")
    public void encodeEncodeSpaces() {
        assertThat(new Atbash().encode("O M G"))
                .isEqualTo("lnt");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode mindblowingly")
    public void encodeEncodeMindblowingly() {
        assertThat(new Atbash().encode("mindblowingly"))
                .isEqualTo("nrmwy oldrm tob");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode numbers")
    public void encodeEncodeNumbers() {
        assertThat(new Atbash().encode("Testing,1 2 3, testing."))
                .isEqualTo("gvhgr mt123 gvhgr mt");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode deep thought")
    public void encodeEncodeDeepThought() {
        assertThat(new Atbash().encode("Truth is fiction."))
                .isEqualTo("gifgs rhurx grlm");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode all the letters")
    public void encodeEncodeAllTheLetters() {
        assertThat(new Atbash().encode("The quick brown fox jumps over the lazy dog."))
                .isEqualTo("gsvjf rxpyi ldmul cqfnk hlevi gsvoz abwlt");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode exercism")
    public void decodeDecodeExercism() {
        assertThat(new Atbash().decode("vcvix rhn"))
                .isEqualTo("exercism");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode a sentence")
    public void decodeDecodeASentence() {
        assertThat(new Atbash().decode("zmlyh gzxov rhlug vmzhg vkkrm thglm v"))
                .isEqualTo("anobstacleisoftenasteppingstone");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode numbers")
    public void decodeDecodeNumbers() {
        assertThat(new Atbash().decode("gvhgr mt123 gvhgr mt"))
                .isEqualTo("testing123testing");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode all the letters")
    public void decodeDecodeAllTheLetters() {
        assertThat(new Atbash().decode("gsvjf rxpyi ldmul cqfnk hlevi gsvoz abwlt"))
                .isEqualTo("thequickbrownfoxjumpsoverthelazydog");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode with too many spaces")
    public void decodeDecodeWithTooManySpaces() {
        assertThat(new Atbash().decode("vc vix    r hn"))
                .isEqualTo("exercism");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode with no spaces")
    public void decodeDecodeWithNoSpaces() {
        assertThat(new Atbash().decode("zmlyhgzxovrhlugvmzhgvkkrmthglmv"))
                .isEqualTo("anobstacleisoftenasteppingstone");
    }

}
