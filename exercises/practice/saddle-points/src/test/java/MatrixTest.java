import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class MatrixTest {

    @Test
    @DisplayName("Can identify single saddle point")
    public void canIdentifySingleSaddlePoint() {
        Matrix matrix = new Matrix(List.of(
                List.of(9, 8, 7),
                List.of(5, 3, 2),
                List.of(6, 6, 7)
        ));

        assertThat(matrix.getSaddlePoints())
                .isEqualTo(Set.of(new MatrixCoordinate(2, 1)));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Can identify that empty matrix has no saddle points")
    public void canIdentifyThatEmptyMatrixHasNoSaddlePoints() {
        Matrix matrix = new Matrix(List.of(List.of()));

        assertThat(matrix.getSaddlePoints())
                .isEqualTo(Set.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Can identify lack of saddle points when there are none")
    public void canIdentifyLackOfSaddlePointsWhenThereAreNone() {
        Matrix matrix = new Matrix(List.of(
                List.of(1, 2, 3),
                List.of(3, 1, 2),
                List.of(2, 3, 1)
        ));

        assertThat(matrix.getSaddlePoints())
                .isEqualTo(Set.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Can identify multiple saddle points in a column")
    public void canIdentifyMultipleSaddlePointsInAColumn() {
        Matrix matrix = new Matrix(List.of(
                List.of(4, 5, 4),
                List.of(3, 5, 5),
                List.of(1, 5, 4)
        ));

        assertThat(matrix.getSaddlePoints())
                .isEqualTo(Set.of(new MatrixCoordinate(1, 2), new MatrixCoordinate(2, 2), new MatrixCoordinate(3, 2)));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Can identify multiple saddle points in a row")
    public void canIdentifyMultipleSaddlePointsInARow() {
        Matrix matrix = new Matrix(List.of(
                List.of(6, 7, 8),
                List.of(5, 5, 5),
                List.of(7, 5, 6)
        ));

        assertThat(matrix.getSaddlePoints())
                .isEqualTo(Set.of(new MatrixCoordinate(2, 1), new MatrixCoordinate(2, 2), new MatrixCoordinate(2, 3)));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Can identify saddle point in bottom right corner")
    public void canIdentifySaddlePointInBottomRightCorner() {
        Matrix matrix = new Matrix(List.of(
                List.of(8, 7, 9),
                List.of(6, 7, 6),
                List.of(3, 2, 5)
        ));

        assertThat(matrix.getSaddlePoints())
                .isEqualTo(Set.of(new MatrixCoordinate(3, 3)));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Can identify saddle points in a non square matrix")
    public void canIdentifySaddlePointsInANonSquareMatrix() {
        Matrix matrix = new Matrix(List.of(List.of(3, 1, 3), List.of(3, 2, 4)));

        assertThat(matrix.getSaddlePoints())
                .isEqualTo(Set.of(new MatrixCoordinate(1, 3), new MatrixCoordinate(1, 1)));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Can identify that saddle points in a single column matrix are those "
            + "with the minimum value")
    public void canIdentifyThatSaddlePointsInASingleColumnMatrixAreThoseWithTheMi() {
        Matrix matrix = new Matrix(List.of(
                List.of(2),
                List.of(1),
                List.of(4),
                List.of(1)
        ));

        assertThat(matrix.getSaddlePoints())
                .isEqualTo(Set.of(new MatrixCoordinate(2, 1), new MatrixCoordinate(4, 1)));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Can identify that saddle points in a single row matrix are those with "
            + "the maximum value")
    public void canIdentifyThatSaddlePointsInASingleRowMatrixAreThoseWithTheMaxim() {
        Matrix matrix = new Matrix(List.of(List.of(2, 5, 3, 5)));

        assertThat(matrix.getSaddlePoints())
                .isEqualTo(Set.of(new MatrixCoordinate(1, 2), new MatrixCoordinate(1, 4)));
    }

}
