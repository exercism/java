import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class ProteinTranslatorTest {

    private ProteinTranslator proteinTranslator;

    @BeforeEach
    public void setUp() {
        proteinTranslator = new ProteinTranslator();
    }

    @Test
    @DisplayName("Empty RNA sequence results in no proteins")
    public void emptyRnaSequenceResultsInNoProteins() {

        assertThat(proteinTranslator.translate(""))
                .isEqualTo(List.of());

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Methionine RNA sequence")
    public void methionineRnaSequence() {

        assertThat(proteinTranslator.translate("AUG"))
                .isEqualTo(List.of("Methionine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Phenylalanine RNA sequence 1")
    public void phenylalanineRnaSequence1() {

        assertThat(proteinTranslator.translate("UUU"))
                .isEqualTo(List.of("Phenylalanine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Phenylalanine RNA sequence 2")
    public void phenylalanineRnaSequence2() {

        assertThat(proteinTranslator.translate("UUC"))
                .isEqualTo(List.of("Phenylalanine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Leucine RNA sequence 1")
    public void leucineRnaSequence1() {

        assertThat(proteinTranslator.translate("UUA"))
                .isEqualTo(List.of("Leucine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Leucine RNA sequence 2")
    public void leucineRnaSequence2() {

        assertThat(proteinTranslator.translate("UUG"))
                .isEqualTo(List.of("Leucine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Serine RNA sequence 1")
    public void serineRnaSequence1() {

        assertThat(proteinTranslator.translate("UCU"))
                .isEqualTo(List.of("Serine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Serine RNA sequence 2")
    public void serineRnaSequence2() {

        assertThat(proteinTranslator.translate("UCC"))
                .isEqualTo(List.of("Serine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Serine RNA sequence 3")
    public void serineRnaSequence3() {

        assertThat(proteinTranslator.translate("UCA"))
                .isEqualTo(List.of("Serine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Serine RNA sequence 4")
    public void serineRnaSequence4() {

        assertThat(proteinTranslator.translate("UCG"))
                .isEqualTo(List.of("Serine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Tyrosine RNA sequence 1")
    public void tyrosineRnaSequence1() {

        assertThat(proteinTranslator.translate("UAU"))
                .isEqualTo(List.of("Tyrosine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Tyrosine RNA sequence 2")
    public void tyrosineRnaSequence2() {

        assertThat(proteinTranslator.translate("UAC"))
                .isEqualTo(List.of("Tyrosine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cysteine RNA sequence 1")
    public void cysteineRnaSequence1() {

        assertThat(proteinTranslator.translate("UGU"))
                .isEqualTo(List.of("Cysteine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Cysteine RNA sequence 2")
    public void cysteineRnaSequence2() {

        assertThat(proteinTranslator.translate("UGC"))
                .isEqualTo(List.of("Cysteine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Tryptophan RNA sequence")
    public void tryptophanRnaSequence() {

        assertThat(proteinTranslator.translate("UGG"))
                .isEqualTo(List.of("Tryptophan"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("STOP codon RNA sequence 1")
    public void stopCodonRnaSequence1() {

        assertThat(proteinTranslator.translate("UAA"))
                .isEqualTo(List.of());

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("STOP codon RNA sequence 2")
    public void stopCodonRnaSequence2() {

        assertThat(proteinTranslator.translate("UAG"))
                .isEqualTo(List.of());

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("STOP codon RNA sequence 3")
    public void stopCodonRnaSequence3() {

        assertThat(proteinTranslator.translate("UGA"))
                .isEqualTo(List.of());

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sequence of two protein codons translates into proteins")
    public void sequenceOfTwoProteinCodonsTranslatesIntoProteins() {

        assertThat(proteinTranslator.translate("UUUUUU"))
                .isEqualTo(List.of("Phenylalanine", "Phenylalanine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sequence of two different protein codons translates into proteins")
    public void sequenceOfTwoDifferentProteinCodonsTranslatesIntoProteins() {

        assertThat(proteinTranslator.translate("UUAUUG"))
                .isEqualTo(List.of("Leucine", "Leucine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Translate RNA strand into correct protein list")
    public void translateRnaStrandIntoCorrectProteinList() {

        assertThat(proteinTranslator.translate("AUGUUUUGG"))
                .isEqualTo(List.of("Methionine", "Phenylalanine", "Tryptophan"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Translation stops if STOP codon at beginning of sequence")
    public void translationStopsIfStopCodonAtBeginningOfSequence() {

        assertThat(proteinTranslator.translate("UAGUGG"))
                .isEqualTo(List.of());

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Translation stops if STOP codon at end of two-codon sequence")
    public void translationStopsIfStopCodonAtEndOfTwoCodonSequence() {

        assertThat(proteinTranslator.translate("UGGUAG"))
                .isEqualTo(List.of("Tryptophan"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Translation stops if STOP codon at end of three-codon sequence")
    public void translationStopsIfStopCodonAtEndOfThreeCodonSequence() {

        assertThat(proteinTranslator.translate("AUGUUUUAA"))
                .isEqualTo(List.of("Methionine", "Phenylalanine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Translation stops if STOP codon in middle of three-codon sequence")
    public void translationStopsIfStopCodonInMiddleOfThreeCodonSequence() {

        assertThat(proteinTranslator.translate("UGGUAGUGG"))
                .isEqualTo(List.of("Tryptophan"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Translation stops if STOP codon in middle of six-codon sequence")
    public void translationStopsIfStopCodonInMiddleOfSixCodonSequence() {

        assertThat(proteinTranslator.translate("UGGUGUUAUUAAUGGUUU"))
                .isEqualTo(List.of("Tryptophan", "Cysteine", "Tyrosine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sequence of two non-STOP codons does not translate to a STOP codon")
    public void sequenceOfTwoNonStopCodonsDoesNotTranslateToAStopCodon() {

        assertThat(proteinTranslator.translate("AUGAUG"))
                .isEqualTo(List.of("Methionine", "Methionine"));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Non-existing codon can't translate")
    public void nonExistingCodonCanTTranslate() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> proteinTranslator.translate("AAA"))
                .withMessage("Invalid codon");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Unknown amino acids, not part of a codon, can't translate")
    public void unknownAminoAcidsNotPartOfACodonCanTTranslate() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> proteinTranslator.translate("XYZ"))
                .withMessage("Invalid codon");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Incomplete RNA sequence can't translate")
    public void incompleteRnaSequenceCanTTranslate() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> proteinTranslator.translate("AUGU"))
                .withMessage("Invalid codon");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Incomplete RNA sequence can translate if valid until a STOP codon")
    public void incompleteRnaSequenceCanTranslateIfValidUntilAStopCodon() {

        assertThat(proteinTranslator.translate("UUCUUCUAAUGGU"))
                .isEqualTo(List.of("Phenylalanine", "Phenylalanine"));

    }

}
