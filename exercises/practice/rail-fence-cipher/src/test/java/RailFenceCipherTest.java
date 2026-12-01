import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RailFenceCipherTest {

    @Test
    @DisplayName("encode -> encode with two rails")
    public void encodeEncodeWithTwoRails() {
        assertThat(new RailFenceCipher(2)
                .getEncryptedData("XOXOXOXOXOXOXOXOXO"))
                .isEqualTo("XXXXXXXXXOOOOOOOOO");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode with three rails")
    public void encodeEncodeWithThreeRails() {
        assertThat(new RailFenceCipher(3)
                .getEncryptedData("WEAREDISCOVEREDFLEEATONCE"))
                .isEqualTo("WECRLTEERDSOEEFEAOCAIVDEN");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("encode -> encode with ending in the middle")
    public void encodeEncodeWithEndingInTheMiddle() {
        assertThat(new RailFenceCipher(4)
                .getEncryptedData("EXERCISES"))
                .isEqualTo("ESXIEECSR");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode with three rails")
    public void decodeDecodeWithThreeRails() {
        assertThat(new RailFenceCipher(3)
                .getDecryptedData("TEITELHDVLSNHDTISEIIEA"))
                .isEqualTo("THEDEVILISINTHEDETAILS");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode with five rails")
    public void decodeDecodeWithFiveRails() {
        assertThat(new RailFenceCipher(5)
                .getDecryptedData("EIEXMSMESAORIWSCE"))
                .isEqualTo("EXERCISMISAWESOME");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("decode -> decode with six rails")
    public void decodeDecodeWithSixRails() {
        assertThat(new RailFenceCipher(6)
                .getDecryptedData("133714114238148966225439541018335470986172518171757571896261"))
                .isEqualTo("112358132134558914423337761098715972584418167651094617711286");
    }

}
