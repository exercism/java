import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class FlattenerTest {

    @Test
    @DisplayName("empty")
    public void empty() {
        assertThat(new Flattener().flatten(List.of()))
                .isEqualTo(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("no nesting")
    public void noNesting() {
        assertThat(new Flattener().flatten(List.of(0, 1, 2)))
                .isEqualTo(List.of(0, 1, 2));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("flattens a nested array")
    public void flattensANestedArray() {
        assertThat(new Flattener().flatten(List.of(List.of(List.of()))))
                .isEqualTo(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("flattens array with just integers present")
    public void flattensArrayWithJustIntegersPresent() {
        assertThat(new Flattener().flatten(List.of(1, List.of(2, 3, 4, 5, 6, 7), 8)))
                .isEqualTo(List.of(1, 2, 3, 4, 5, 6, 7, 8));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("5 level nesting")
    public void test5LevelNesting() {
        assertThat(new Flattener().flatten(List.of(
                        0,
                        2,
                        List.of(List.of(2, 3), 8, 100, 4, List.of(List.of(List.of(50)))),
                        -2
                )))
                .isEqualTo(List.of(
                        0,
                        2,
                        2,
                        3,
                        8,
                        100,
                        4,
                        50,
                        -2
                ));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("6 level nesting")
    public void test6LevelNesting() {
        assertThat(new Flattener().flatten(List.of(
                        1,
                        List.of(
                        2,
                        List.of(List.of(3)),
                        List.of(4, List.of(List.of(5))),
                        6,
                        7
                ),
                        8
                )))
                .isEqualTo(List.of(1, 2, 3, 4, 5, 6, 7, 8));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("null values are omitted from the final result")
    public void nullValuesAreOmittedFromTheFinalResult() {
        assertThat(new Flattener().flatten(java.util.Arrays.asList(1, 2, null)))
                .isEqualTo(List.of(1, 2));
    }

}
