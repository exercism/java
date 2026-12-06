import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class BracketCheckerTest {

    @Test
    @DisplayName("paired square brackets")
    public void pairedSquareBrackets() {
        assertThat(new BracketChecker("[]").areBracketsMatchedAndNestedCorrectly())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("empty string")
    public void emptyString() {
        assertThat(new BracketChecker("").areBracketsMatchedAndNestedCorrectly())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("unpaired brackets")
    public void unpairedBrackets() {
        assertThat(new BracketChecker("[[").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("wrong ordered brackets")
    public void wrongOrderedBrackets() {
        assertThat(new BracketChecker("}{").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("wrong closing bracket")
    public void wrongClosingBracket() {
        assertThat(new BracketChecker("{]").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("paired with whitespace")
    public void pairedWithWhitespace() {
        assertThat(new BracketChecker("{ }").areBracketsMatchedAndNestedCorrectly())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("partially paired brackets")
    public void partiallyPairedBrackets() {
        assertThat(new BracketChecker("{[])").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("simple nested brackets")
    public void simpleNestedBrackets() {
        assertThat(new BracketChecker("{[]}").areBracketsMatchedAndNestedCorrectly())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("several paired brackets")
    public void severalPairedBrackets() {
        assertThat(new BracketChecker("{}[]").areBracketsMatchedAndNestedCorrectly())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("paired and nested brackets")
    public void pairedAndNestedBrackets() {
        assertThat(new BracketChecker("([{}({}[])])").areBracketsMatchedAndNestedCorrectly())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("unopened closing brackets")
    public void unopenedClosingBrackets() {
        assertThat(new BracketChecker("{[)][]}").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("unpaired and nested brackets")
    public void unpairedAndNestedBrackets() {
        assertThat(new BracketChecker("([{])").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("paired and wrong nested brackets")
    public void pairedAndWrongNestedBrackets() {
        assertThat(new BracketChecker("[({]})").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("paired and wrong nested brackets but innermost are correct")
    public void pairedAndWrongNestedBracketsButInnermostAreCorrect() {
        assertThat(new BracketChecker("[({}])").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("paired and incomplete brackets")
    public void pairedAndIncompleteBrackets() {
        assertThat(new BracketChecker("{}[").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("too many closing brackets")
    public void tooManyClosingBrackets() {
        assertThat(new BracketChecker("[]]").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("early unexpected brackets")
    public void earlyUnexpectedBrackets() {
        assertThat(new BracketChecker(")()").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("early mismatched brackets")
    public void earlyMismatchedBrackets() {
        assertThat(new BracketChecker("{)()").areBracketsMatchedAndNestedCorrectly())
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("math expression")
    public void mathExpression() {
        assertThat(new BracketChecker("(((185 + 223.85) * 15) - 543)/2").areBracketsMatchedAndNestedCorrectly())
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("complex latex expression")
    public void complexLatexExpression() {
        assertThat(new BracketChecker("\\left(\\begin{array}{cc} \\frac{1}{3} & x\\\\ \\mathrm{e}^{x} "
                        + "&... x^2 \\end{array}\\right)").areBracketsMatchedAndNestedCorrectly())
                .isTrue();
    }

}
