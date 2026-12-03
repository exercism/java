import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class PascalsTriangleGeneratorTest {

    private PascalsTriangleGenerator pascalsTriangleGenerator;

    @BeforeEach
    public void setUp() {
        pascalsTriangleGenerator = new PascalsTriangleGenerator();
    }

    @Test
    @DisplayName("zero rows")
    public void zeroRows() {
        assertThat(pascalsTriangleGenerator.generateTriangle(0))
                .isDeepEqualTo(new int[][]{});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("single row")
    public void singleRow() {
        assertThat(pascalsTriangleGenerator.generateTriangle(1))
                .isDeepEqualTo(new int[][]{{1}});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two rows")
    public void twoRows() {
        assertThat(pascalsTriangleGenerator.generateTriangle(2))
                .isDeepEqualTo(new int[][]{{1}, {1, 1}});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("three rows")
    public void threeRows() {
        assertThat(pascalsTriangleGenerator.generateTriangle(3))
                .isDeepEqualTo(new int[][]{{1}, {1, 1}, {1, 2, 1}});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("four rows")
    public void fourRows() {
        assertThat(pascalsTriangleGenerator.generateTriangle(4))
                .isDeepEqualTo(new int[][]{
                        {1},
                        {1, 1},
                        {1, 2, 1},
                        {1, 3, 3, 1}
                });
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("five rows")
    public void fiveRows() {
        assertThat(pascalsTriangleGenerator.generateTriangle(5))
                .isDeepEqualTo(new int[][]{
                        {1},
                        {1, 1},
                        {1, 2, 1},
                        {1, 3, 3, 1},
                        {1, 4, 6, 4, 1}
                });
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("six rows")
    public void sixRows() {
        assertThat(pascalsTriangleGenerator.generateTriangle(6))
                .isDeepEqualTo(new int[][]{
                        {1},
                        {1, 1},
                        {1, 2, 1},
                        {1, 3, 3, 1},
                        {1, 4, 6, 4, 1},
                        {1, 5, 10, 10, 5, 1}
                });
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ten rows")
    public void tenRows() {
        assertThat(pascalsTriangleGenerator.generateTriangle(10))
                .isDeepEqualTo(new int[][]{
                        {1},
                        {1, 1},
                        {1, 2, 1},
                        {1, 3, 3, 1},
                        {1, 4, 6, 4, 1},
                        {1, 5, 10, 10, 5, 1},
                        {1, 6, 15, 20, 15, 6, 1},
                        {1, 7, 21, 35, 35, 21, 7, 1},
                        {1, 8, 28, 56, 70, 56, 28, 8, 1},
                        {1, 9, 36, 84, 126, 126, 84, 36, 9, 1}
                });
    }

}
