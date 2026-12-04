import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RectangleCounterTest {

    @Test
    @DisplayName("no rows")
    public void noRows() {
        assertThat(new RectangleCounter().countRectangles(new String[]{}))
                .isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("no columns")
    public void noColumns() {
        String[] grid = new String[]{
            ""
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("no rectangles")
    public void noRectangles() {
        String[] grid = new String[]{
            " "
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one rectangle")
    public void oneRectangle() {
        String[] grid = new String[]{
            "+-+",
            "| |",
            "+-+"
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two rectangles without shared parts")
    public void twoRectanglesWithoutSharedParts() {
        String[] grid = new String[]{
            "  +-+",
            "  | |",
            "+-+-+",
            "| |  ",
            "+-+  "
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("five rectangles with shared parts")
    public void fiveRectanglesWithSharedParts() {
        String[] grid = new String[]{
            "  +-+",
            "  | |",
            "+-+-+",
            "| | |",
            "+-+-+"
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(5);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rectangle of height 1 is counted")
    public void rectangleOfHeight1IsCounted() {
        String[] grid = new String[]{
            "+--+",
            "+--+"
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rectangle of width 1 is counted")
    public void rectangleOfWidth1IsCounted() {
        String[] grid = new String[]{
            "++",
            "||",
            "++"
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("1x1 square is counted")
    public void test1x1SquareIsCounted() {
        String[] grid = new String[]{
            "++",
            "++"
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("only complete rectangles are counted")
    public void onlyCompleteRectanglesAreCounted() {
        String[] grid = new String[]{
            "  +-+",
            "    |",
            "+-+-+",
            "| | -",
            "+-+-+"
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rectangles can be of different sizes")
    public void rectanglesCanBeOfDifferentSizes() {
        String[] grid = new String[]{
            "+------+----+",
            "|      |    |",
            "+---+--+    |",
            "|   |       |",
            "+---+-------+"
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("corner is required for a rectangle to be complete")
    public void cornerIsRequiredForARectangleToBeComplete() {
        String[] grid = new String[]{
            "+------+----+",
            "|      |    |",
            "+------+    |",
            "|   |       |",
            "+---+-------+"
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("large input with many rectangles")
    public void largeInputWithManyRectangles() {
        String[] grid = new String[]{
            "+---+--+----+",
            "|   +--+----+",
            "+---+--+    |",
            "|   +--+----+",
            "+---+--+--+-+",
            "+---+--+--+-+",
            "+------+  | |",
            "          +-+"
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(60);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rectangles must have four sides")
    public void rectanglesMustHaveFourSides() {
        String[] grid = new String[]{
            "+-+ +-+",
            "| | | |",
            "+-+-+-+",
            "  | |  ",
            "+-+-+-+",
            "| | | |",
            "+-+ +-+"
        };
        assertThat(new RectangleCounter().countRectangles(grid))
                .isEqualTo(5);
    }

}
