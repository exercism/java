import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SpiralMatrixBuilderTest {

    private SpiralMatrixBuilder spiralMatrixBuilder;

    @BeforeEach
    public void setUp() {
        spiralMatrixBuilder = new SpiralMatrixBuilder();
    }

    @Test
    @DisplayName("empty spiral")
    public void emptySpiral() {

        assertThat(spiralMatrixBuilder.buildMatrixOfSize(0)).isEmpty();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("trivial spiral")
    public void trivialSpiral() {

        int[][] expected = new int[][]{{1}};
        assertThat(spiralMatrixBuilder.buildMatrixOfSize(1)).isDeepEqualTo(expected);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("spiral of size 2")
    public void spiralOfSize2() {

        int[][] expected = new int[][]{{1, 2}, {4, 3}};
        assertThat(spiralMatrixBuilder.buildMatrixOfSize(2)).isDeepEqualTo(expected);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("spiral of size 3")
    public void spiralOfSize3() {

        int[][] expected = new int[][]{{1, 2, 3}, {8, 9, 4}, {7, 6, 5}};
        assertThat(spiralMatrixBuilder.buildMatrixOfSize(3)).isDeepEqualTo(expected);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("spiral of size 4")
    public void spiralOfSize4() {

        int[][] expected = new int[][]{
            {1, 2, 3, 4},
            {12, 13, 14, 5},
            {11, 16, 15, 6},
            {10, 9, 8, 7}
        };
        assertThat(spiralMatrixBuilder.buildMatrixOfSize(4)).isDeepEqualTo(expected);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("spiral of size 5")
    public void spiralOfSize5() {

        int[][] expected = new int[][]{
            {1, 2, 3, 4, 5},
            {16, 17, 18, 19, 6},
            {15, 24, 25, 20, 7},
            {14, 23, 22, 21, 8},
            {13, 12, 11, 10, 9}
        };
        assertThat(spiralMatrixBuilder.buildMatrixOfSize(5)).isDeepEqualTo(expected);

    }

}
