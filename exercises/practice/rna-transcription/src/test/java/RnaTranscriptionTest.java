import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RnaTranscriptionTest {

    @Test
    @DisplayName("Empty RNA sequence")
    public void emptyRnaSequence() {
        assertThat(new RnaTranscription().transcribe(""))
                .isEqualTo("");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("RNA complement of cytosine is guanine")
    public void rnaComplementOfCytosineIsGuanine() {
        assertThat(new RnaTranscription().transcribe("C"))
                .isEqualTo("G");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("RNA complement of guanine is cytosine")
    public void rnaComplementOfGuanineIsCytosine() {
        assertThat(new RnaTranscription().transcribe("G"))
                .isEqualTo("C");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("RNA complement of thymine is adenine")
    public void rnaComplementOfThymineIsAdenine() {
        assertThat(new RnaTranscription().transcribe("T"))
                .isEqualTo("A");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("RNA complement of adenine is uracil")
    public void rnaComplementOfAdenineIsUracil() {
        assertThat(new RnaTranscription().transcribe("A"))
                .isEqualTo("U");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("RNA complement")
    public void rnaComplement() {
        assertThat(new RnaTranscription().transcribe("ACGTGGTCTTAA"))
                .isEqualTo("UGCACCAGAAUU");
    }

}
