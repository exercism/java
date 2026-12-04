import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class GameOfLifeTest {

    @Test
    @DisplayName("empty matrix")
    public void emptyMatrix() {
        int[][] matrix = new int[][]{};
        int[][] expected = new int[][]{};

        assertThat(new GameOfLife().tick(matrix))
                .isDeepEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("live cells with zero live neighbors die")
    public void liveCellsWithZeroLiveNeighborsDie() {
        int[][] matrix = new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        int[][] expected = new int[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 0}};

        assertThat(new GameOfLife().tick(matrix))
                .isDeepEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("live cells with only one live neighbor die")
    public void liveCellsWithOnlyOneLiveNeighborDie() {
        int[][] matrix = new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 1, 0}};
        int[][] expected = new int[][]{{0, 0, 0}, {0, 0, 0}, {0, 0, 0}};

        assertThat(new GameOfLife().tick(matrix))
                .isDeepEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("live cells with two live neighbors stay alive")
    public void liveCellsWithTwoLiveNeighborsStayAlive() {
        int[][] matrix = new int[][]{{1, 0, 1}, {1, 0, 1}, {1, 0, 1}};
        int[][] expected = new int[][]{{0, 0, 0}, {1, 0, 1}, {0, 0, 0}};

        assertThat(new GameOfLife().tick(matrix))
                .isDeepEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("live cells with three live neighbors stay alive")
    public void liveCellsWithThreeLiveNeighborsStayAlive() {
        int[][] matrix = new int[][]{{0, 1, 0}, {1, 0, 0}, {1, 1, 0}};
        int[][] expected = new int[][]{{0, 0, 0}, {1, 0, 0}, {1, 1, 0}};

        assertThat(new GameOfLife().tick(matrix))
                .isDeepEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("dead cells with three live neighbors become alive")
    public void deadCellsWithThreeLiveNeighborsBecomeAlive() {
        int[][] matrix = new int[][]{{1, 1, 0}, {0, 0, 0}, {1, 0, 0}};
        int[][] expected = new int[][]{{0, 0, 0}, {1, 1, 0}, {0, 0, 0}};

        assertThat(new GameOfLife().tick(matrix))
                .isDeepEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("live cells with four or more neighbors die")
    public void liveCellsWithFourOrMoreNeighborsDie() {
        int[][] matrix = new int[][]{{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};
        int[][] expected = new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}};

        assertThat(new GameOfLife().tick(matrix))
                .isDeepEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("bigger matrix")
    public void biggerMatrix() {
        int[][] matrix = new int[][]{
            {1, 1, 0, 1, 1, 0, 0, 0},
            {1, 0, 1, 1, 0, 0, 0, 0},
            {1, 1, 1, 0, 0, 1, 1, 1},
            {0, 0, 0, 0, 0, 1, 1, 0},
            {1, 0, 0, 0, 1, 1, 0, 0},
            {1, 1, 0, 0, 0, 1, 1, 1},
            {0, 0, 1, 0, 1, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 1, 1}
        };
        int[][] expected = new int[][]{
            {1, 1, 0, 1, 1, 0, 0, 0},
            {0, 0, 0, 0, 0, 1, 1, 0},
            {1, 0, 1, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 1},
            {1, 1, 0, 0, 1, 0, 0, 1},
            {1, 1, 0, 1, 0, 0, 0, 1},
            {1, 0, 0, 0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 1, 1}
        };

        assertThat(new GameOfLife().tick(matrix))
                .isDeepEqualTo(expected);
    }

}
