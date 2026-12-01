import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class BowlingGameTest {

    @Test
    @DisplayName("should be able to score a game with all zeros")
    public void shouldBeAbleToScoreAGameWithAllZeros() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("should be able to score a game with no strikes or spares")
    public void shouldBeAbleToScoreAGameWithNoStrikesOrSpares() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            3, 6, 3, 6, 3, 6, 3, 6, 3, 6,
            3, 6, 3, 6, 3, 6, 3, 6, 3, 6
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(90);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a spare followed by zeros is worth ten points")
    public void aSpareFollowedByZerosIsWorthTenPoints() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            6, 4, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(10);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("points scored in the roll after a spare are counted twice")
    public void pointsScoredInTheRollAfterASpareAreCountedTwice() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            6, 4, 3, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(16);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("consecutive spares each get a one roll bonus")
    public void consecutiveSparesEachGetAOneRollBonus() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            5, 5, 3, 7, 4, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(31);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a spare in the last frame gets a one roll bonus that is counted once")
    public void aSpareInTheLastFrameGetsAOneRollBonusThatIsCountedOnce() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 7, 3,
            7
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(17);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a strike earns ten points in a frame with a single roll")
    public void aStrikeEarnsTenPointsInAFrameWithASingleRoll() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            10, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(10);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("points scored in the two rolls after a strike are counted twice as a bonus")
    public void pointsScoredInTheTwoRollsAfterAStrikeAreCountedTwiceAsABonus() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            10, 5, 3, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(26);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("consecutive strikes each get the two roll bonus")
    public void consecutiveStrikesEachGetTheTwoRollBonus() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            10, 10, 10, 5, 3, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(81);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a strike in the last frame gets a two roll bonus that is counted once")
    public void aStrikeInTheLastFrameGetsATwoRollBonusThatIsCountedOnce() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10, 7,
            1
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(18);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rolling a spare with the two roll bonus does not get a bonus roll")
    public void rollingASpareWithTheTwoRollBonusDoesNotGetABonusRoll() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10, 7,
            3
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(20);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("strikes with the two roll bonus do not get bonus rolls")
    public void strikesWithTheTwoRollBonusDoNotGetBonusRolls() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10, 10,
            10
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(30);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last two strikes followed by only last bonus with non strike points")
    public void lastTwoStrikesFollowedByOnlyLastBonusWithNonStrikePoints() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 10, 10, 0, 1
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(31);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a strike with the one roll bonus after a spare in the last frame does not get a bonus")
    public void aStrikeWithTheOneRollBonusAfterASpareInTheLastFrameDoesNotGetABon() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 7, 3,
            10
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(20);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("all strikes is a perfect game")
    public void allStrikesIsAPerfectGame() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            10, 10, 10, 10, 10, 10, 10, 10, 10, 10,
            10, 10
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(300);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("rolls cannot score negative points")
    public void rollsCannotScoreNegativePoints() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{};
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> game.roll(-1))
                .withMessage("Negative roll is invalid");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a roll cannot score more than 10 points")
    public void aRollCannotScoreMoreThan10Points() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{};
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> game.roll(11))
                .withMessage("Pin count exceeds pins on the lane");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two rolls in a frame cannot score more than 10 points")
    public void twoRollsInAFrameCannotScoreMoreThan10Points() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{5};
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> game.roll(6))
                .withMessage("Pin count exceeds pins on the lane");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("bonus roll after a strike in the last frame cannot score more than 10 points")
    public void bonusRollAfterAStrikeInTheLastFrameCannotScoreMoreThan10Points() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> game.roll(11))
                .withMessage("Pin count exceeds pins on the lane");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two bonus rolls after a strike in the last frame cannot score more than 10 points")
    public void twoBonusRollsAfterAStrikeInTheLastFrameCannotScoreMoreThan10Point() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10, 5
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> game.roll(6))
                .withMessage("Pin count exceeds pins on the lane");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two bonus rolls after a strike in the last frame can score more than "
            + "10 points if one is a strike")
    public void twoBonusRollsAfterAStrikeInTheLastFrameCanScoreMoreThan10PointsIf() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10, 10,
            6
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThat(game.score()).isEqualTo(26);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the second bonus rolls after a strike in the last frame cannot be a "
            + "strike if the first one is not a strike")
    public void theSecondBonusRollsAfterAStrikeInTheLastFrameCannotBeAStrikeIfThe() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10, 6
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> game.roll(10))
                .withMessage("Pin count exceeds pins on the lane");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("second bonus roll after a strike in the last frame cannot score more than 10 points")
    public void secondBonusRollAfterAStrikeInTheLastFrameCannotScoreMoreThan10Poi() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10, 10
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> game.roll(11))
                .withMessage("Pin count exceeds pins on the lane");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("an unstarted game cannot be scored")
    public void anUnstartedGameCannotBeScored() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{};
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(game::score)
                .withMessage("Score cannot be taken until the end of the game");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("an incomplete game cannot be scored")
    public void anIncompleteGameCannotBeScored() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{0, 0};
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(game::score)
                .withMessage("Score cannot be taken until the end of the game");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("cannot roll if game already has ten frames")
    public void cannotRollIfGameAlreadyHasTenFrames() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> game.roll(0))
                .withMessage("Cannot roll after game is over");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("bonus rolls for a strike in the last frame must be rolled before score "
            + "can be calculated")
    public void bonusRollsForAStrikeInTheLastFrameMustBeRolledBeforeScoreCanBeCal() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(game::score)
                .withMessage("Score cannot be taken until the end of the game");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both bonus rolls for a strike in the last frame must be rolled before "
            + "score can be calculated")
    public void bothBonusRollsForAStrikeInTheLastFrameMustBeRolledBeforeScoreCanB() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10, 10
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(game::score)
                .withMessage("Score cannot be taken until the end of the game");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("bonus roll for a spare in the last frame must be rolled before score "
            + "can be calculated")
    public void bonusRollForASpareInTheLastFrameMustBeRolledBeforeScoreCanBeCalcu() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 7, 3
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(game::score)
                .withMessage("Score cannot be taken until the end of the game");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("cannot roll after bonus roll for spare")
    public void cannotRollAfterBonusRollForSpare() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 7, 3,
            2
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> game.roll(2))
                .withMessage("Cannot roll after game is over");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("cannot roll after bonus rolls for strike")
    public void cannotRollAfterBonusRollsForStrike() {
        BowlingGame game = new BowlingGame();
        int[] rolls = new int[]{
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 10, 3,
            2
        };
        for (int pins : rolls) {
            game.roll(pins);
        }
        assertThatExceptionOfType(IllegalStateException.class)
                .isThrownBy(() -> game.roll(2))
                .withMessage("Cannot roll after game is over");
    }

}
