import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RunLengthEncodingTest {

    private RunLengthEncoding runLengthEncoding;

    @BeforeEach
    public void setUp() {
        runLengthEncoding = new RunLengthEncoding();
    }

    @Test
    @DisplayName("run-length encode a string -> empty string")
    public void runLengthEncodeAStringEmptyString() {

        assertThat(runLengthEncoding.encode(""))
                .isEqualTo("");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length encode a string -> single characters only are encoded without count")
    public void runLengthEncodeAStringSingleCharactersOnlyAreEncodedWithoutCount() {

        assertThat(runLengthEncoding.encode("XYZ"))
                .isEqualTo("XYZ");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length encode a string -> string with no single characters")
    public void runLengthEncodeAStringStringWithNoSingleCharacters() {

        assertThat(runLengthEncoding.encode("AABBBCCCC"))
                .isEqualTo("2A3B4C");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length encode a string -> single characters mixed with repeated characters")
    public void runLengthEncodeAStringSingleCharactersMixedWithRepeatedCharacters() {

        assertThat(runLengthEncoding.encode("WWWWWWWWWWWWBWWWWWWWWWWWWBBBWWWWWWWWWWWWWWWWWWWWWWWWB"))
                .isEqualTo("12WB12W3B24WB");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length encode a string -> multiple whitespace mixed in string")
    public void runLengthEncodeAStringMultipleWhitespaceMixedInString() {

        assertThat(runLengthEncoding.encode("  hsqq qww  "))
                .isEqualTo("2 hs2q q2w2 ");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length encode a string -> lowercase characters")
    public void runLengthEncodeAStringLowercaseCharacters() {

        assertThat(runLengthEncoding.encode("aabbbcccc"))
                .isEqualTo("2a3b4c");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length decode a string -> empty string")
    public void runLengthDecodeAStringEmptyString() {

        assertThat(runLengthEncoding.decode(""))
                .isEqualTo("");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length decode a string -> single characters only")
    public void runLengthDecodeAStringSingleCharactersOnly() {

        assertThat(runLengthEncoding.decode("XYZ"))
                .isEqualTo("XYZ");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length decode a string -> string with no single characters")
    public void runLengthDecodeAStringStringWithNoSingleCharacters() {

        assertThat(runLengthEncoding.decode("2A3B4C"))
                .isEqualTo("AABBBCCCC");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length decode a string -> single characters with repeated characters")
    public void runLengthDecodeAStringSingleCharactersWithRepeatedCharacters() {

        assertThat(runLengthEncoding.decode("12WB12W3B24WB"))
                .isEqualTo("WWWWWWWWWWWWBWWWWWWWWWWWWBBBWWWWWWWWWWWWWWWWWWWWWWWWB");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length decode a string -> multiple whitespace mixed in string")
    public void runLengthDecodeAStringMultipleWhitespaceMixedInString() {

        assertThat(runLengthEncoding.decode("2 hs2q q2w2 "))
                .isEqualTo("  hsqq qww  ");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("run-length decode a string -> lowercase string")
    public void runLengthDecodeAStringLowercaseString() {

        assertThat(runLengthEncoding.decode("2a3b4c"))
                .isEqualTo("aabbbcccc");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode and then decode -> encode followed by decode gives original string")
    public void encodeAndThenDecodeEncodeFollowedByDecodeGivesOriginalString() {

        assertThat(runLengthEncoding.decode(runLengthEncoding.encode("zzz ZZ  zZ")))
                .isEqualTo("zzz ZZ  zZ");

    }

}
