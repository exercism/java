import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class EtlTest {

    private Etl etl;

    @BeforeEach
    public void setUp() {
        etl = new Etl();
    }

    @Test
    @DisplayName("single letter")
    public void singleLetter() {
        Map<Integer, List<String>> legacy = Map.ofEntries(Map.entry(1, List.of("A")));
        Map<String, Integer> expected = Map.ofEntries(Map.entry("a", 1));

        assertThat(etl.transform(legacy)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("single score with multiple letters")
    public void singleScoreWithMultipleLetters() {
        Map<Integer, List<String>> legacy = Map.ofEntries(Map.entry(1, List.of("A", "E", "I", "O", "U")));
        Map<String, Integer> expected = Map.ofEntries(
                Map.entry("a", 1),
                Map.entry("e", 1),
                Map.entry("i", 1),
                Map.entry("o", 1),
                Map.entry("u", 1)
        );

        assertThat(etl.transform(legacy)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple scores with multiple letters")
    public void multipleScoresWithMultipleLetters() {
        Map<Integer, List<String>> legacy = Map.ofEntries(
                Map.entry(1, List.of("A", "E")),
                Map.entry(2, List.of("D", "G"))
        );
        Map<String, Integer> expected = Map.ofEntries(
                Map.entry("a", 1),
                Map.entry("d", 2),
                Map.entry("e", 1),
                Map.entry("g", 2)
        );

        assertThat(etl.transform(legacy)).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple scores with differing numbers of letters")
    public void multipleScoresWithDifferingNumbersOfLetters() {
        Map<Integer, List<String>> legacy = Map.ofEntries(
                Map.entry(1, List.of("A", "E", "I", "O", "U", "L", "N", "R", "S", "T")),
                Map.entry(2, List.of("D", "G")),
                Map.entry(3, List.of("B", "C", "M", "P")),
                Map.entry(4, List.of("F", "H", "V", "W", "Y")),
                Map.entry(5, List.of("K")),
                Map.entry(8, List.of("J", "X")),
                Map.entry(10, List.of("Q", "Z"))
        );
        Map<String, Integer> expected = Map.ofEntries(
                Map.entry("a", 1),
                Map.entry("b", 3),
                Map.entry("c", 3),
                Map.entry("d", 2),
                Map.entry("e", 1),
                Map.entry("f", 4),
                Map.entry("g", 2),
                Map.entry("h", 4),
                Map.entry("i", 1),
                Map.entry("j", 8),
                Map.entry("k", 5),
                Map.entry("l", 1),
                Map.entry("m", 3),
                Map.entry("n", 1),
                Map.entry("o", 1),
                Map.entry("p", 3),
                Map.entry("q", 10),
                Map.entry("r", 1),
                Map.entry("s", 1),
                Map.entry("t", 1),
                Map.entry("u", 1),
                Map.entry("v", 4),
                Map.entry("w", 4),
                Map.entry("x", 8),
                Map.entry("y", 4),
                Map.entry("z", 10)
        );

        assertThat(etl.transform(legacy)).isEqualTo(expected);
    }

}
