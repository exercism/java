import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class MatrixTest {

    @Test
    @DisplayName("extract row from one number matrix")
    public void extractRowFromOneNumberMatrix() {
        assertThat(new Matrix("1").getRow(1))
                .isEqualTo(new int[]{1});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can extract row")
    public void canExtractRow() {
        assertThat(new Matrix("1 2\n3 4").getRow(2))
                .isEqualTo(new int[]{3, 4});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("extract row where numbers have different widths")
    public void extractRowWhereNumbersHaveDifferentWidths() {
        assertThat(new Matrix("1 2\n10 20").getRow(2))
                .isEqualTo(new int[]{10, 20});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can extract row from non-square matrix with no corresponding column")
    public void canExtractRowFromNonSquareMatrixWithNoCorrespondingColumn() {
        assertThat(new Matrix("1 2 3\n4 5 6\n7 8 9\n8 7 6").getRow(4))
                .isEqualTo(new int[]{8, 7, 6});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("extract column from one number matrix")
    public void extractColumnFromOneNumberMatrix() {
        assertThat(new Matrix("1").getColumn(1))
                .isEqualTo(new int[]{1});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can extract column")
    public void canExtractColumn() {
        assertThat(new Matrix("1 2 3\n4 5 6\n7 8 9").getColumn(3))
                .isEqualTo(new int[]{3, 6, 9});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can extract column from non-square matrix with no corresponding row")
    public void canExtractColumnFromNonSquareMatrixWithNoCorrespondingRow() {
        assertThat(new Matrix("1 2 3 4\n5 6 7 8\n9 8 7 6").getColumn(4))
                .isEqualTo(new int[]{4, 8, 6});
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("extract column where numbers have different widths")
    public void extractColumnWhereNumbersHaveDifferentWidths() {
        assertThat(new Matrix("89 1903 3\n18 3 1\n9 4 800").getColumn(2))
                .isEqualTo(new int[]{1903, 3, 4});
    }

}
