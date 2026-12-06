import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class FlowerFieldBoardTest {

    @Test
    @DisplayName("no rows")
    public void noRows() {
        List<String> inputBoard = List.of();
        List<String> expected = List.of();
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("no columns")
    public void noColumns() {
        List<String> inputBoard = List.of("");
        List<String> expected = List.of("");
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("no flowers")
    public void noFlowers() {
        List<String> inputBoard = List.of(
                        "   ",
                        "   ",
                        "   "
                );
        List<String> expected = List.of(
                        "   ",
                        "   ",
                        "   "
                );
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("garden full of flowers")
    public void gardenFullOfFlowers() {
        List<String> inputBoard = List.of(
                        "***",
                        "***",
                        "***"
                );
        List<String> expected = List.of(
                        "***",
                        "***",
                        "***"
                );
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("flower surrounded by spaces")
    public void flowerSurroundedBySpaces() {
        List<String> inputBoard = List.of(
                        "   ",
                        " * ",
                        "   "
                );
        List<String> expected = List.of(
                        "111",
                        "1*1",
                        "111"
                );
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("space surrounded by flowers")
    public void spaceSurroundedByFlowers() {
        List<String> inputBoard = List.of(
                        "***",
                        "* *",
                        "***"
                );
        List<String> expected = List.of(
                        "***",
                        "*8*",
                        "***"
                );
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("horizontal line")
    public void horizontalLine() {
        List<String> inputBoard = List.of(" * * ");
        List<String> expected = List.of("1*2*1");
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("horizontal line, flowers at edges")
    public void horizontalLineFlowersAtEdges() {
        List<String> inputBoard = List.of("*   *");
        List<String> expected = List.of("*1 1*");
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("vertical line")
    public void verticalLine() {
        List<String> inputBoard = List.of(
                        " ",
                        "*",
                        " ",
                        "*",
                        " "
                );
        List<String> expected = List.of(
                        "1",
                        "*",
                        "2",
                        "*",
                        "1"
                );
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("vertical line, flowers at edges")
    public void verticalLineFlowersAtEdges() {
        List<String> inputBoard = List.of(
                        "*",
                        " ",
                        " ",
                        " ",
                        "*"
                );
        List<String> expected = List.of(
                        "*",
                        "1",
                        " ",
                        "1",
                        "*"
                );
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("cross")
    public void cross() {
        List<String> inputBoard = List.of(
                        "  *  ",
                        "  *  ",
                        "*****",
                        "  *  ",
                        "  *  "
                );
        List<String> expected = List.of(
                        " 2*2 ",
                        "25*52",
                        "*****",
                        "25*52",
                        " 2*2 "
                );
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("large garden")
    public void largeGarden() {
        List<String> inputBoard = List.of(
                        " *  * ",
                        "  *   ",
                        "    * ",
                        "   * *",
                        " *  * ",
                        "      "
                );
        List<String> expected = List.of(
                        "1*22*1",
                        "12*322",
                        " 123*2",
                        "112*4*",
                        "1*22*2",
                        "111111"
                );
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple adjacent flowers")
    public void multipleAdjacentFlowers() {
        List<String> inputBoard = List.of(" ** ");
        List<String> expected = List.of("1**1");
        List<String> actual = new FlowerFieldBoard(inputBoard).withNumbers();

        assertThat(actual).isEqualTo(expected);
    }

}
