import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ConnectTest {

    @Test
    @DisplayName("an empty board has no winner")
    public void anEmptyBoardHasNoWinner() {
        String[] board = new String[]{
            ". . . . .",
            " . . . . .",
            "  . . . . .",
            "   . . . . .",
            "    . . . . ."
        };
        assertThat(new Connect(board).computeWinner()).isEqualTo(Winner.NONE);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("X can win on a 1x1 board")
    public void xCanWinOnA1x1Board() {
        String[] board = new String[]{
            "X"
        };
        assertThat(new Connect(board).computeWinner()).isEqualTo(Winner.PLAYER_X);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("O can win on a 1x1 board")
    public void oCanWinOnA1x1Board() {
        String[] board = new String[]{
            "O"
        };
        assertThat(new Connect(board).computeWinner()).isEqualTo(Winner.PLAYER_O);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("only edges does not make a winner")
    public void onlyEdgesDoesNotMakeAWinner() {
        String[] board = new String[]{
            "O O O X",
            " X . . X",
            "  X . . X",
            "   X O O O"
        };
        assertThat(new Connect(board).computeWinner()).isEqualTo(Winner.NONE);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("illegal diagonal does not make a winner")
    public void illegalDiagonalDoesNotMakeAWinner() {
        String[] board = new String[]{
            "X O . .",
            " O X X X",
            "  O X O .",
            "   . O X .",
            "    X X O O"
        };
        assertThat(new Connect(board).computeWinner()).isEqualTo(Winner.NONE);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("nobody wins crossing adjacent angles")
    public void nobodyWinsCrossingAdjacentAngles() {
        String[] board = new String[]{
            "X . . .",
            " . X O .",
            "  O . X O",
            "   . O . X",
            "    . . O ."
        };
        assertThat(new Connect(board).computeWinner()).isEqualTo(Winner.NONE);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("X wins crossing from left to right")
    public void xWinsCrossingFromLeftToRight() {
        String[] board = new String[]{
            ". O . .",
            " O X X X",
            "  O X O .",
            "   X X O X",
            "    . O X ."
        };
        assertThat(new Connect(board).computeWinner()).isEqualTo(Winner.PLAYER_X);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("O wins crossing from top to bottom")
    public void oWinsCrossingFromTopToBottom() {
        String[] board = new String[]{
            ". O . .",
            " O X X X",
            "  O O O .",
            "   X X O X",
            "    . O X ."
        };
        assertThat(new Connect(board).computeWinner()).isEqualTo(Winner.PLAYER_O);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("X wins using a convoluted path")
    public void xWinsUsingAConvolutedPath() {
        String[] board = new String[]{
            ". X X . .",
            " X . X . X",
            "  . X . X .",
            "   . X X . .",
            "    O O O O O"
        };
        assertThat(new Connect(board).computeWinner()).isEqualTo(Winner.PLAYER_X);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("X wins using a spiral path")
    public void xWinsUsingASpiralPath() {
        String[] board = new String[]{
            "O X X X X X X X X",
            " O X O O O O O O O",
            "  O X O X X X X X O",
            "   O X O X O O O X O",
            "    O X O X X X O X O",
            "     O X O O O X O X O",
            "      O X X X X X O X O",
            "       O O O O O O O X O",
            "        X X X X X X X X O"
        };
        assertThat(new Connect(board).computeWinner()).isEqualTo(Winner.PLAYER_X);
    }

}
