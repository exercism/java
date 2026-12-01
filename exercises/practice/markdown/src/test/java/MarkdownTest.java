import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class MarkdownTest {

    @Test
    @DisplayName("parses normal text as a paragraph")
    public void parsesNormalTextAsAParagraph() {
        assertThat(new Markdown().parse("This will be a paragraph"))
                .isEqualTo("<p>This will be a paragraph</p>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("parsing italics")
    public void parsingItalics() {
        assertThat(new Markdown().parse("_This will be italic_"))
                .isEqualTo("<p><em>This will be italic</em></p>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("parsing bold text")
    public void parsingBoldText() {
        assertThat(new Markdown().parse("__This will be bold__"))
                .isEqualTo("<p><strong>This will be bold</strong></p>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("mixed normal, italics and bold text")
    public void mixedNormalItalicsAndBoldText() {
        assertThat(new Markdown().parse("This will _be_ __mixed__"))
                .isEqualTo("<p>This will <em>be</em> <strong>mixed</strong></p>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with h1 header level")
    public void withH1HeaderLevel() {
        assertThat(new Markdown().parse("# This will be an h1"))
                .isEqualTo("<h1>This will be an h1</h1>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with h2 header level")
    public void withH2HeaderLevel() {
        assertThat(new Markdown().parse("## This will be an h2"))
                .isEqualTo("<h2>This will be an h2</h2>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with h3 header level")
    public void withH3HeaderLevel() {
        assertThat(new Markdown().parse("### This will be an h3"))
                .isEqualTo("<h3>This will be an h3</h3>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with h4 header level")
    public void withH4HeaderLevel() {
        assertThat(new Markdown().parse("#### This will be an h4"))
                .isEqualTo("<h4>This will be an h4</h4>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with h5 header level")
    public void withH5HeaderLevel() {
        assertThat(new Markdown().parse("##### This will be an h5"))
                .isEqualTo("<h5>This will be an h5</h5>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with h6 header level")
    public void withH6HeaderLevel() {
        assertThat(new Markdown().parse("###### This will be an h6"))
                .isEqualTo("<h6>This will be an h6</h6>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("h7 header level is a paragraph")
    public void h7HeaderLevelIsAParagraph() {
        assertThat(new Markdown().parse("####### This will not be an h7"))
                .isEqualTo("<p>####### This will not be an h7</p>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("unordered lists")
    public void unorderedLists() {
        assertThat(new Markdown().parse("* Item 1\n* Item 2"))
                .isEqualTo("<ul><li>Item 1</li><li>Item 2</li></ul>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("With a little bit of everything")
    public void withALittleBitOfEverything() {
        assertThat(new Markdown().parse("# Header!\n* __Bold Item__\n* _Italic Item_"))
                .isEqualTo("<h1>Header!</h1><ul><li><strong>Bold "
                        + "Item</strong></li><li><em>Italic Item</em></li></ul>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with markdown symbols in the header text that should not be interpreted")
    public void withMarkdownSymbolsInTheHeaderTextThatShouldNotBeInterpreted() {
        assertThat(new Markdown().parse("# This is a header with # and * in the text"))
                .isEqualTo("<h1>This is a header with # and * in the text</h1>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with markdown symbols in the list item text that should not be interpreted")
    public void withMarkdownSymbolsInTheListItemTextThatShouldNotBeInterpreted() {
        assertThat(new Markdown().parse("* Item 1 with a # in the text\n* Item 2 with * in the text"))
                .isEqualTo("<ul><li>Item 1 with a # in the text</li><li>Item 2 with * in the "
                        + "text</li></ul>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with markdown symbols in the paragraph text that should not be interpreted")
    public void withMarkdownSymbolsInTheParagraphTextThatShouldNotBeInterpreted() {
        assertThat(new Markdown().parse("This is a paragraph with # and * in the text"))
                .isEqualTo("<p>This is a paragraph with # and * in the text</p>");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("unordered lists close properly with preceding and following lines")
    public void unorderedListsCloseProperlyWithPrecedingAndFollowingLines() {
        assertThat(new Markdown().parse("# Start a list\n* Item 1\n* Item 2\nEnd a list"))
                .isEqualTo("<h1>Start a list</h1><ul><li>Item 1</li><li>Item "
                        + "2</li></ul><p>End a list</p>");
    }

}
