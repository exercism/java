import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class HammingTest {

    @Test
    @DisplayName("empty strands")
    public void emptyStrands() {

        assertThat(new Hamming("", "").getHammingDistance())
                .isEqualTo(0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("single letter identical strands")
    public void singleLetterIdenticalStrands() {

        assertThat(new Hamming("A", "A").getHammingDistance())
                .isEqualTo(0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("single letter different strands")
    public void singleLetterDifferentStrands() {

        assertThat(new Hamming("G", "T").getHammingDistance())
                .isEqualTo(1);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("long identical strands")
    public void longIdenticalStrands() {

        assertThat(new Hamming("GGACTGAAATCTG", "GGACTGAAATCTG").getHammingDistance())
                .isEqualTo(0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("long different strands")
    public void longDifferentStrands() {

        assertThat(new Hamming("GGACGGATTCTG", "AGGACGGATTCT").getHammingDistance())
                .isEqualTo(9);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("disallow first strand longer")
    public void disallowFirstStrandLonger() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Hamming("AATG", "AAA"))
                .withMessage("strands must be of equal length");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("disallow second strand longer")
    public void disallowSecondStrandLonger() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Hamming("ATA", "AGTG"))
                .withMessage("strands must be of equal length");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("disallow empty first strand")
    public void disallowEmptyFirstStrand() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Hamming("", "G"))
                .withMessage("strands must be of equal length");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("disallow empty second strand")
    public void disallowEmptySecondStrand() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new Hamming("G", ""))
                .withMessage("strands must be of equal length");

    }

}
