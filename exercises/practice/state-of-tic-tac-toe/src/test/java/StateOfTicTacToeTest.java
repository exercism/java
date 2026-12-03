import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class StateOfTicTacToeTest {

    private StateOfTicTacToe stateOfTicTacToe;

    @BeforeEach
    public void setUp() {
        stateOfTicTacToe = new StateOfTicTacToe();
    }

    @Test
    @DisplayName("Won games -> Finished game where X won via left column victory")
    public void wonGamesFinishedGameWhereXWonViaLeftColumnVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XOO", "X  ", "X  "}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where X won via middle column victory")
    public void wonGamesFinishedGameWhereXWonViaMiddleColumnVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"OXO", " X ", " X "}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where X won via right column victory")
    public void wonGamesFinishedGameWhereXWonViaRightColumnVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"OOX", "  X", "  X"}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where O won via left column victory")
    public void wonGamesFinishedGameWhereOWonViaLeftColumnVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"OXX", "OX ", "O  "}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where O won via middle column victory")
    public void wonGamesFinishedGameWhereOWonViaMiddleColumnVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XOX", " OX", " O "}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where O won via right column victory")
    public void wonGamesFinishedGameWhereOWonViaRightColumnVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XXO", " XO", "  O"}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where X won via top row victory")
    public void wonGamesFinishedGameWhereXWonViaTopRowVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XXX", "XOO", "O  "}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where X won via middle row victory")
    public void wonGamesFinishedGameWhereXWonViaMiddleRowVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"O  ", "XXX", " O "}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where X won via bottom row victory")
    public void wonGamesFinishedGameWhereXWonViaBottomRowVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{" OO", "O X", "XXX"}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where O won via top row victory")
    public void wonGamesFinishedGameWhereOWonViaTopRowVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"OOO", "XXO", "XX "}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where O won via middle row victory")
    public void wonGamesFinishedGameWhereOWonViaMiddleRowVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XX ", "OOO", "X  "}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where O won via bottom row victory")
    public void wonGamesFinishedGameWhereOWonViaBottomRowVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XOX", " XX", "OOO"}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where X won via falling diagonal victory")
    public void wonGamesFinishedGameWhereXWonViaFallingDiagonalVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XOO", " X ", "  X"}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where X won via rising diagonal victory")
    public void wonGamesFinishedGameWhereXWonViaRisingDiagonalVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"O X", "OX ", "X  "}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where O won via falling diagonal victory")
    public void wonGamesFinishedGameWhereOWonViaFallingDiagonalVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"OXX", "OOX", "X O"}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where O won via rising diagonal victory")
    public void wonGamesFinishedGameWhereOWonViaRisingDiagonalVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"  O", " OX", "OXX"}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where X won via a row and a column victory")
    public void wonGamesFinishedGameWhereXWonViaARowAndAColumnVictory() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XXX", "XOO", "XOO"}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Won games -> Finished game where X won via two diagonal victories")
    public void wonGamesFinishedGameWhereXWonViaTwoDiagonalVictories() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XOX", "OXO", "XOX"}))
                .isEqualTo(GameState.WIN);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Drawn games -> Draw")
    public void drawnGamesDraw() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XOX", "XXO", "OXO"}))
                .isEqualTo(GameState.DRAW);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Drawn games -> Another draw")
    public void drawnGamesAnotherDraw() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"XXO", "OXX", "XOO"}))
                .isEqualTo(GameState.DRAW);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Ongoing games -> Ongoing game: one move in")
    public void ongoingGamesOngoingGameOneMoveIn() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"   ", "X  ", "   "}))
                .isEqualTo(GameState.ONGOING);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Ongoing games -> Ongoing game: two moves in")
    public void ongoingGamesOngoingGameTwoMovesIn() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"O  ", " X ", "   "}))
                .isEqualTo(GameState.ONGOING);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Ongoing games -> Ongoing game: five moves in")
    public void ongoingGamesOngoingGameFiveMovesIn() {

        assertThat(stateOfTicTacToe.determineState(new String[]{"X  ", " XO", "OX "}))
                .isEqualTo(GameState.ONGOING);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Invalid boards -> Invalid board: X went twice")
    public void invalidBoardsInvalidBoardXWentTwice() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> stateOfTicTacToe.determineState(new String[]{"XX ", "   ", "   "}))
                .withMessage("Wrong turn order: X went twice");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Invalid boards -> Invalid board: O started")
    public void invalidBoardsInvalidBoardOStarted() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> stateOfTicTacToe.determineState(new String[]{"OOX", "   ", "   "}))
                .withMessage("Wrong turn order: O started");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Invalid boards -> Invalid board: X won and O kept playing")
    public void invalidBoardsInvalidBoardXWonAndOKeptPlaying() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> stateOfTicTacToe.determineState(new String[]{"XXX", "OOO", "   "}))
                .withMessage("Impossible board: game should have ended after the game was won");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Invalid boards -> Invalid board: players kept playing after a win")
    public void invalidBoardsInvalidBoardPlayersKeptPlayingAfterAWin() {

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> stateOfTicTacToe.determineState(new String[]{"XXX", "OOO", "XOX"}))
                .withMessage("Impossible board: game should have ended after the game was won");

    }

}
