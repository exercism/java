import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class SgfParsingTest {

    @Test
    @DisplayName("empty input")
    public void emptyInput() throws SgfParsingException {
        assertThatExceptionOfType(SgfParsingException.class)
                .isThrownBy(() -> new SgfParsing().parse(""));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("tree with no nodes")
    public void treeWithNoNodes() throws SgfParsingException {
        assertThatExceptionOfType(SgfParsingException.class)
                .isThrownBy(() -> new SgfParsing().parse("()"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("node without tree")
    public void nodeWithoutTree() throws SgfParsingException {
        assertThatExceptionOfType(SgfParsingException.class)
                .isThrownBy(() -> new SgfParsing().parse(";"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("node without properties")
    public void nodeWithoutProperties() throws SgfParsingException {
        SgfNode expected = new SgfNode();
        assertThat(new SgfParsing().parse("(;)")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("single node tree")
    public void singleNodeTree() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of("A", List.of("B")));
        assertThat(new SgfParsing().parse("(;A[B])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple properties")
    public void multipleProperties() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of(
                "A", List.of("b"),
                "C", List.of("d")
        ));
        assertThat(new SgfParsing().parse("(;A[b]C[d])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("properties without delimiter")
    public void propertiesWithoutDelimiter() throws SgfParsingException {
        assertThatExceptionOfType(SgfParsingException.class)
                .isThrownBy(() -> new SgfParsing().parse("(;A)"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("all lowercase property")
    public void allLowercaseProperty() throws SgfParsingException {
        assertThatExceptionOfType(SgfParsingException.class)
                .isThrownBy(() -> new SgfParsing().parse("(;a[b])"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("upper and lowercase property")
    public void upperAndLowercaseProperty() throws SgfParsingException {
        assertThatExceptionOfType(SgfParsingException.class)
                .isThrownBy(() -> new SgfParsing().parse("(;Aa[b])"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two nodes")
    public void twoNodes() throws SgfParsingException {
        SgfNode expected = new SgfNode(
                Map.of("A", List.of("B")),
                List.of(
                        new SgfNode(Map.of("B", List.of("C")))
                )
        );
        assertThat(new SgfParsing().parse("(;A[B];B[C])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two child trees")
    public void twoChildTrees() throws SgfParsingException {
        SgfNode expected = new SgfNode(
                Map.of("A", List.of("B")),
                List.of(
                        new SgfNode(Map.of("B", List.of("C"))),
                        new SgfNode(Map.of("C", List.of("D")))
                )
        );
        assertThat(new SgfParsing().parse("(;A[B](;B[C])(;C[D]))")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple property values")
    public void multiplePropertyValues() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of("A", List.of("b", "c", "d")));
        assertThat(new SgfParsing().parse("(;A[b][c][d])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("within property values, whitespace characters such as tab are converted to spaces")
    public void withinPropertyValuesWhitespaceCharactersSuchAsTabAreConvertedToSp() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of("A", List.of("hello  world")));
        assertThat(new SgfParsing().parse("(;A[hello\t\tworld])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("within property values, newlines remain as newlines")
    public void withinPropertyValuesNewlinesRemainAsNewlines() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of("A", List.of("hello\n\nworld")));
        assertThat(new SgfParsing().parse("(;A[hello\n\nworld])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("escaped closing bracket within property value becomes just a closing bracket")
    public void escapedClosingBracketWithinPropertyValueBecomesJustAClosingBracke() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of("A", List.of("]")));
        assertThat(new SgfParsing().parse("(;A[\\]])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("escaped backslash in property value becomes just a backslash")
    public void escapedBackslashInPropertyValueBecomesJustABackslash() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of("A", List.of("\\")));
        assertThat(new SgfParsing().parse("(;A[\\\\])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("opening bracket within property value doesn't need to be escaped")
    public void openingBracketWithinPropertyValueDoesnTNeedToBeEscaped() throws SgfParsingException {
        SgfNode expected = new SgfNode(
                Map.of(
                "A", List.of("x[y]z", "foo"),
                "B", List.of("bar")
        ),
                List.of(
                        new SgfNode(Map.of("C", List.of("baz")))
                )
        );
        assertThat(new SgfParsing().parse("(;A[x[y\\]z][foo]B[bar];C[baz])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("semicolon in property value doesn't need to be escaped")
    public void semicolonInPropertyValueDoesnTNeedToBeEscaped() throws SgfParsingException {
        SgfNode expected = new SgfNode(
                Map.of(
                "A", List.of("a;b", "foo"),
                "B", List.of("bar")
        ),
                List.of(
                        new SgfNode(Map.of("C", List.of("baz")))
                )
        );
        assertThat(new SgfParsing().parse("(;A[a;b][foo]B[bar];C[baz])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("parentheses in property value don't need to be escaped")
    public void parenthesesInPropertyValueDonTNeedToBeEscaped() throws SgfParsingException {
        SgfNode expected = new SgfNode(
                Map.of(
                "A", List.of("x(y)z", "foo"),
                "B", List.of("bar")
        ),
                List.of(
                        new SgfNode(Map.of("C", List.of("baz")))
                )
        );
        assertThat(new SgfParsing().parse("(;A[x(y)z][foo]B[bar];C[baz])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("escaped tab in property value is converted to space")
    public void escapedTabInPropertyValueIsConvertedToSpace() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of("A", List.of("hello world")));
        assertThat(new SgfParsing().parse("(;A[hello\\\tworld])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("escaped newline in property value is converted to nothing at all")
    public void escapedNewlineInPropertyValueIsConvertedToNothingAtAll() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of("A", List.of("helloworld")));
        assertThat(new SgfParsing().parse("(;A[hello\\\nworld])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("escaped t and n in property value are just letters, not whitespace")
    public void escapedTAndNInPropertyValueAreJustLettersNotWhitespace() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of("A", List.of("t = t and n = n")));
        assertThat(new SgfParsing().parse("(;A[\\t = t and \\n = n])")).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("mixing various kinds of whitespace and escaped characters in property value")
    public void mixingVariousKindsOfWhitespaceAndEscapedCharactersInPropertyValue() throws SgfParsingException {
        SgfNode expected = new SgfNode(Map.of("A", List.of("]b\ncd  e\\ ]")));
        assertThat(new SgfParsing().parse("(;A[\\]b\nc\\\nd\t\te\\\\ \\\n\\]])")).isEqualTo(expected);
    }

}
