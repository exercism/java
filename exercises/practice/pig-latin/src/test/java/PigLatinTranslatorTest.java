import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class PigLatinTranslatorTest {

    @Test
    @DisplayName("ay is added to words that start with vowels -> word beginning with a")
    public void ayIsAddedToWordsThatStartWithVowelsWordBeginningWithA() {
        assertThat(new PigLatinTranslator().translate("apple"))
                .isEqualTo("appleay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ay is added to words that start with vowels -> word beginning with e")
    public void ayIsAddedToWordsThatStartWithVowelsWordBeginningWithE() {
        assertThat(new PigLatinTranslator().translate("ear"))
                .isEqualTo("earay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ay is added to words that start with vowels -> word beginning with i")
    public void ayIsAddedToWordsThatStartWithVowelsWordBeginningWithI() {
        assertThat(new PigLatinTranslator().translate("igloo"))
                .isEqualTo("iglooay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ay is added to words that start with vowels -> word beginning with o")
    public void ayIsAddedToWordsThatStartWithVowelsWordBeginningWithO() {
        assertThat(new PigLatinTranslator().translate("object"))
                .isEqualTo("objectay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ay is added to words that start with vowels -> word beginning with u")
    public void ayIsAddedToWordsThatStartWithVowelsWordBeginningWithU() {
        assertThat(new PigLatinTranslator().translate("under"))
                .isEqualTo("underay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ay is added to words that start with vowels -> word beginning with a "
            + "vowel and followed by a qu")
    public void ayIsAddedToWordsThatStartWithVowelsWordBeginningWithAVowelAndFoll() {
        assertThat(new PigLatinTranslator().translate("equal"))
                .isEqualTo("equalay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("first letter and ay are moved to the end of words that start with "
            + "consonants -> word beginning with p")
    public void firstLetterAndAyAreMovedToTheEndOfWordsThatStartWithConsonantsWor() {
        assertThat(new PigLatinTranslator().translate("pig"))
                .isEqualTo("igpay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("first letter and ay are moved to the end of words that start with "
            + "consonants -> word beginning with k")
    public void firstLetterAndAyAreMovedToTheEndOfWordsThatStartWithConsonantsWor2() {
        assertThat(new PigLatinTranslator().translate("koala"))
                .isEqualTo("oalakay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("first letter and ay are moved to the end of words that start with "
            + "consonants -> word beginning with x")
    public void firstLetterAndAyAreMovedToTheEndOfWordsThatStartWithConsonantsWor3() {
        assertThat(new PigLatinTranslator().translate("xenon"))
                .isEqualTo("enonxay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("first letter and ay are moved to the end of words that start with "
            + "consonants -> word beginning with q without a following u")
    public void firstLetterAndAyAreMovedToTheEndOfWordsThatStartWithConsonantsWor4() {
        assertThat(new PigLatinTranslator().translate("qat"))
                .isEqualTo("atqay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("some letter clusters are treated like a single consonant -> word beginning with ch")
    public void someLetterClustersAreTreatedLikeASingleConsonantWordBeginningWith() {
        assertThat(new PigLatinTranslator().translate("chair"))
                .isEqualTo("airchay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("some letter clusters are treated like a single consonant -> word beginning with qu")
    public void someLetterClustersAreTreatedLikeASingleConsonantWordBeginningWith2() {
        assertThat(new PigLatinTranslator().translate("queen"))
                .isEqualTo("eenquay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("some letter clusters are treated like a single consonant -> word "
            + "beginning with qu and a preceding consonant")
    public void someLetterClustersAreTreatedLikeASingleConsonantWordBeginningWith3() {
        assertThat(new PigLatinTranslator().translate("square"))
                .isEqualTo("aresquay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("some letter clusters are treated like a single consonant -> word beginning with th")
    public void someLetterClustersAreTreatedLikeASingleConsonantWordBeginningWith4() {
        assertThat(new PigLatinTranslator().translate("therapy"))
                .isEqualTo("erapythay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("some letter clusters are treated like a single consonant -> word beginning with thr")
    public void someLetterClustersAreTreatedLikeASingleConsonantWordBeginningWith5() {
        assertThat(new PigLatinTranslator().translate("thrush"))
                .isEqualTo("ushthray");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("some letter clusters are treated like a single consonant -> word beginning with sch")
    public void someLetterClustersAreTreatedLikeASingleConsonantWordBeginningWith6() {
        assertThat(new PigLatinTranslator().translate("school"))
                .isEqualTo("oolschay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("some letter clusters are treated like a single vowel -> word beginning with yt")
    public void someLetterClustersAreTreatedLikeASingleVowelWordBeginningWithYt() {
        assertThat(new PigLatinTranslator().translate("yttria"))
                .isEqualTo("yttriaay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("some letter clusters are treated like a single vowel -> word beginning with xr")
    public void someLetterClustersAreTreatedLikeASingleVowelWordBeginningWithXr() {
        assertThat(new PigLatinTranslator().translate("xray"))
                .isEqualTo("xrayay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("position of y in a word determines if it is a consonant or a vowel -> "
            + "y is treated like a consonant at the beginning of a word")
    public void positionOfYInAWordDeterminesIfItIsAConsonantOrAVowelYIsTreatedLik() {
        assertThat(new PigLatinTranslator().translate("yellow"))
                .isEqualTo("ellowyay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("position of y in a word determines if it is a consonant or a vowel -> "
            + "y is treated like a vowel at the end of a consonant cluster")
    public void positionOfYInAWordDeterminesIfItIsAConsonantOrAVowelYIsTreatedLik2() {
        assertThat(new PigLatinTranslator().translate("rhythm"))
                .isEqualTo("ythmrhay");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("position of y in a word determines if it is a consonant or a vowel -> "
            + "y as second letter in two letter word")
    public void positionOfYInAWordDeterminesIfItIsAConsonantOrAVowelYAsSecondLett() {
        assertThat(new PigLatinTranslator().translate("my"))
                .isEqualTo("ymay");
    }

}
