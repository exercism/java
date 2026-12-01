import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class BobTest {

    @Test
    @DisplayName("stating something")
    public void statingSomething() {
        assertThat(new Bob().hey("Tom-ay-to, tom-aaaah-to."))
                .isEqualTo("Whatever.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shouting")
    public void shouting() {
        assertThat(new Bob().hey("WATCH OUT!"))
                .isEqualTo("Whoa, chill out!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shouting gibberish")
    public void shoutingGibberish() {
        assertThat(new Bob().hey("FCECDFCAAB"))
                .isEqualTo("Whoa, chill out!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("asking a question")
    public void askingAQuestion() {
        assertThat(new Bob().hey("Does this cryogenic chamber make me look fat?"))
                .isEqualTo("Sure.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("asking a numeric question")
    public void askingANumericQuestion() {
        assertThat(new Bob().hey("You are, what, like 15?"))
                .isEqualTo("Sure.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("asking gibberish")
    public void askingGibberish() {
        assertThat(new Bob().hey("fffbbcbeab?"))
                .isEqualTo("Sure.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("talking forcefully")
    public void talkingForcefully() {
        assertThat(new Bob().hey("Hi there!"))
                .isEqualTo("Whatever.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("using acronyms in regular speech")
    public void usingAcronymsInRegularSpeech() {
        assertThat(new Bob().hey("It's OK if you don't want to go work for NASA."))
                .isEqualTo("Whatever.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("forceful question")
    public void forcefulQuestion() {
        assertThat(new Bob().hey("WHAT'S GOING ON?"))
                .isEqualTo("Calm down, I know what I'm doing!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shouting numbers")
    public void shoutingNumbers() {
        assertThat(new Bob().hey("1, 2, 3 GO!"))
                .isEqualTo("Whoa, chill out!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("no letters")
    public void noLetters() {
        assertThat(new Bob().hey("1, 2, 3"))
                .isEqualTo("Whatever.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("question with no letters")
    public void questionWithNoLetters() {
        assertThat(new Bob().hey("4?"))
                .isEqualTo("Sure.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shouting with special characters")
    public void shoutingWithSpecialCharacters() {
        assertThat(new Bob().hey("ZOMG THE %^*@#$(*^ ZOMBIES ARE COMING!!11!!1!"))
                .isEqualTo("Whoa, chill out!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shouting with no exclamation mark")
    public void shoutingWithNoExclamationMark() {
        assertThat(new Bob().hey("I HATE THE DENTIST"))
                .isEqualTo("Whoa, chill out!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("statement containing question mark")
    public void statementContainingQuestionMark() {
        assertThat(new Bob().hey("Ending with ? means a question."))
                .isEqualTo("Whatever.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("non-letters with question")
    public void nonLettersWithQuestion() {
        assertThat(new Bob().hey(":) ?"))
                .isEqualTo("Sure.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("prattling on")
    public void prattlingOn() {
        assertThat(new Bob().hey("Wait! Hang on. Are you going to be OK?"))
                .isEqualTo("Sure.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("silence")
    public void silence() {
        assertThat(new Bob().hey(""))
                .isEqualTo("Fine. Be that way!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("prolonged silence")
    public void prolongedSilence() {
        assertThat(new Bob().hey("          "))
                .isEqualTo("Fine. Be that way!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("alternate silence")
    public void alternateSilence() {
        assertThat(new Bob().hey("\t\t\t\t\t\t\t\t\t\t"))
                .isEqualTo("Fine. Be that way!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("starting with whitespace")
    public void startingWithWhitespace() {
        assertThat(new Bob().hey("         hmmmmmmm..."))
                .isEqualTo("Whatever.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ending with whitespace")
    public void endingWithWhitespace() {
        assertThat(new Bob().hey("Okay if like my  spacebar  quite a bit?   "))
                .isEqualTo("Sure.");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("other whitespace")
    public void otherWhitespace() {
        assertThat(new Bob().hey("\n\r \t"))
                .isEqualTo("Fine. Be that way!");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("non-question ending with whitespace")
    public void nonQuestionEndingWithWhitespace() {
        assertThat(new Bob().hey("This is a statement ending with whitespace      "))
                .isEqualTo("Whatever.");
    }

}
