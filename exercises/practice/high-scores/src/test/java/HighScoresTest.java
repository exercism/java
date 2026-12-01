import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class HighScoresTest {

    @Test
    @DisplayName("List of scores")
    public void listOfScores() {
        assertThat(new HighScores(List.of(30, 50, 20, 70)).scores())
                .isEqualTo(List.of(30, 50, 20, 70));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Latest score")
    public void latestScore() {
        assertThat(new HighScores(List.of(100, 0, 90, 30)).latest())
                .isEqualTo(30);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Personal best")
    public void personalBest() {
        assertThat(new HighScores(List.of(40, 100, 70)).personalBest())
                .isEqualTo(100);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Top 3 scores -> Personal top three from a list of scores")
    public void top3ScoresPersonalTopThreeFromAListOfScores() {
        assertThat(new HighScores(List.of(
                        10,
                        30,
                        90,
                        30,
                        100,
                        20,
                        10,
                        0,
                        30,
                        40,
                        40,
                        70,
                        70
                )).personalTopThree())
                .isEqualTo(List.of(100, 90, 70));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Top 3 scores -> Personal top highest to lowest")
    public void top3ScoresPersonalTopHighestToLowest() {
        assertThat(new HighScores(List.of(20, 10, 30)).personalTopThree())
                .isEqualTo(List.of(30, 20, 10));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Top 3 scores -> Personal top when there is a tie")
    public void top3ScoresPersonalTopWhenThereIsATie() {
        assertThat(new HighScores(List.of(40, 20, 40, 30)).personalTopThree())
                .isEqualTo(List.of(40, 40, 30));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Top 3 scores -> Personal top when there are less than 3")
    public void top3ScoresPersonalTopWhenThereAreLessThan3() {
        assertThat(new HighScores(List.of(30, 70)).personalTopThree())
                .isEqualTo(List.of(70, 30));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Top 3 scores -> Personal top when there is only one")
    public void top3ScoresPersonalTopWhenThereIsOnlyOne() {
        assertThat(new HighScores(List.of(40)).personalTopThree())
                .isEqualTo(List.of(40));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Top 3 scores -> Latest score after personal top scores")
    public void top3ScoresLatestScoreAfterPersonalTopScores() {
        HighScores highScores = new HighScores(List.of(70, 50, 20, 30));
        highScores.personalTopThree();
        assertThat(highScores.latest()).isEqualTo(30);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Top 3 scores -> Scores after personal top scores")
    public void top3ScoresScoresAfterPersonalTopScores() {
        HighScores highScores = new HighScores(List.of(30, 50, 20, 70));
        highScores.personalTopThree();
        assertThat(highScores.scores()).isEqualTo(List.of(30, 50, 20, 70));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Top 3 scores -> Latest score after personal best")
    public void top3ScoresLatestScoreAfterPersonalBest() {
        HighScores highScores = new HighScores(List.of(20, 70, 15, 25, 30));
        highScores.personalBest();
        assertThat(highScores.latest()).isEqualTo(30);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Top 3 scores -> Scores after personal best")
    public void top3ScoresScoresAfterPersonalBest() {
        HighScores highScores = new HighScores(List.of(20, 70, 15, 25, 30));
        highScores.personalBest();
        assertThat(highScores.scores()).isEqualTo(List.of(20, 70, 15, 25, 30));
    }

}
