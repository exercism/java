import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class TwelveDaysTest {

    private TwelveDays twelveDays;

    @BeforeEach
    public void setUp() {
        twelveDays = new TwelveDays();
    }

    @Test
    @DisplayName("verse -> first day a partridge in a pear tree")
    public void verseFirstDayAPartridgeInAPearTree() {

        assertThat(twelveDays.verse(1))
                .isEqualTo("On the first day of Christmas my true love gave to me: a Partridge in "
                          + "a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> second day two turtle doves")
    public void verseSecondDayTwoTurtleDoves() {

        assertThat(twelveDays.verse(2))
                .isEqualTo("On the second day of Christmas my true love gave to me: two Turtle "
                          + "Doves, and a Partridge in a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> third day three french hens")
    public void verseThirdDayThreeFrenchHens() {

        assertThat(twelveDays.verse(3))
                .isEqualTo("On the third day of Christmas my true love gave to me: three French "
                          + "Hens, two Turtle Doves, and a Partridge in a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> fourth day four calling birds")
    public void verseFourthDayFourCallingBirds() {

        assertThat(twelveDays.verse(4))
                .isEqualTo("On the fourth day of Christmas my true love gave to me: four Calling "
                          + "Birds, three French Hens, two Turtle Doves, and a Partridge in a Pear "
                          + "Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> fifth day five gold rings")
    public void verseFifthDayFiveGoldRings() {

        assertThat(twelveDays.verse(5))
                .isEqualTo("On the fifth day of Christmas my true love gave to me: five Gold "
                          + "Rings, four Calling Birds, three French Hens, two Turtle Doves, and a "
                          + "Partridge in a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> sixth day six geese-a-laying")
    public void verseSixthDaySixGeeseALaying() {

        assertThat(twelveDays.verse(6))
                .isEqualTo("On the sixth day of Christmas my true love gave to me: six "
                          + "Geese-a-Laying, five Gold Rings, four Calling Birds, three French "
                          + "Hens, two Turtle Doves, and a Partridge in a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> seventh day seven swans-a-swimming")
    public void verseSeventhDaySevenSwansASwimming() {

        assertThat(twelveDays.verse(7))
                .isEqualTo("On the seventh day of Christmas my true love gave to me: seven "
                          + "Swans-a-Swimming, six Geese-a-Laying, five Gold Rings, four Calling "
                          + "Birds, three French Hens, two Turtle Doves, and a Partridge in a Pear "
                          + "Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> eighth day eight maids-a-milking")
    public void verseEighthDayEightMaidsAMilking() {

        assertThat(twelveDays.verse(8))
                .isEqualTo("On the eighth day of Christmas my true love gave to me: eight "
                          + "Maids-a-Milking, seven Swans-a-Swimming, six Geese-a-Laying, five Gold "
                          + "Rings, four Calling Birds, three French Hens, two Turtle Doves, and a "
                          + "Partridge in a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> ninth day nine ladies dancing")
    public void verseNinthDayNineLadiesDancing() {

        assertThat(twelveDays.verse(9))
                .isEqualTo("On the ninth day of Christmas my true love gave to me: nine Ladies "
                          + "Dancing, eight Maids-a-Milking, seven Swans-a-Swimming, six "
                          + "Geese-a-Laying, five Gold Rings, four Calling Birds, three French "
                          + "Hens, two Turtle Doves, and a Partridge in a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> tenth day ten lords-a-leaping")
    public void verseTenthDayTenLordsALeaping() {

        assertThat(twelveDays.verse(10))
                .isEqualTo("On the tenth day of Christmas my true love gave to me: ten "
                          + "Lords-a-Leaping, nine Ladies Dancing, eight Maids-a-Milking, seven "
                          + "Swans-a-Swimming, six Geese-a-Laying, five Gold Rings, four Calling "
                          + "Birds, three French Hens, two Turtle Doves, and a Partridge in a Pear "
                          + "Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> eleventh day eleven pipers piping")
    public void verseEleventhDayElevenPipersPiping() {

        assertThat(twelveDays.verse(11))
                .isEqualTo("On the eleventh day of Christmas my true love gave to me: eleven "
                          + "Pipers Piping, ten Lords-a-Leaping, nine Ladies Dancing, eight "
                          + "Maids-a-Milking, seven Swans-a-Swimming, six Geese-a-Laying, five Gold "
                          + "Rings, four Calling Birds, three French Hens, two Turtle Doves, and a "
                          + "Partridge in a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse -> twelfth day twelve drummers drumming")
    public void verseTwelfthDayTwelveDrummersDrumming() {

        assertThat(twelveDays.verse(12))
                .isEqualTo("On the twelfth day of Christmas my true love gave to me: twelve "
                          + "Drummers Drumming, eleven Pipers Piping, ten Lords-a-Leaping, nine "
                          + "Ladies Dancing, eight Maids-a-Milking, seven Swans-a-Swimming, six "
                          + "Geese-a-Laying, five Gold Rings, four Calling Birds, three French "
                          + "Hens, two Turtle Doves, and a Partridge in a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("lyrics -> recites first three verses of the song")
    public void lyricsRecitesFirstThreeVersesOfTheSong() {

        assertThat(twelveDays.verses(1, 3))
                .isEqualTo("On the first day of Christmas my true love gave to me: a Partridge in "
                          + "a Pear Tree.\n"
                        + "\n"
                        + "On the second day of Christmas my true love gave to me: two Turtle "
                          + "Doves, and a Partridge in a Pear Tree.\n"
                        + "\n"
                        + "On the third day of Christmas my true love gave to me: three French "
                          + "Hens, two Turtle Doves, and a Partridge in a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("lyrics -> recites three verses from the middle of the song")
    public void lyricsRecitesThreeVersesFromTheMiddleOfTheSong() {

        assertThat(twelveDays.verses(4, 6))
                .isEqualTo("On the fourth day of Christmas my true love gave to me: four Calling "
                          + "Birds, three French Hens, two Turtle Doves, and a Partridge in a Pear "
                          + "Tree.\n"
                        + "\n"
                        + "On the fifth day of Christmas my true love gave to me: five Gold "
                          + "Rings, four Calling Birds, three French Hens, two Turtle Doves, and a "
                          + "Partridge in a Pear Tree.\n"
                        + "\n"
                        + "On the sixth day of Christmas my true love gave to me: six "
                          + "Geese-a-Laying, five Gold Rings, four Calling Birds, three French "
                          + "Hens, two Turtle Doves, and a Partridge in a Pear Tree.\n");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("lyrics -> recites the whole song")
    public void lyricsRecitesTheWholeSong() {

        assertThat(twelveDays.sing())
                .isEqualTo("On the first day of Christmas my true love gave to me: a Partridge in "
                          + "a Pear Tree.\n"
                        + "\n"
                        + "On the second day of Christmas my true love gave to me: two Turtle "
                          + "Doves, and a Partridge in a Pear Tree.\n"
                        + "\n"
                        + "On the third day of Christmas my true love gave to me: three French "
                          + "Hens, two Turtle Doves, and a Partridge in a Pear Tree.\n"
                        + "\n"
                        + "On the fourth day of Christmas my true love gave to me: four Calling "
                          + "Birds, three French Hens, two Turtle Doves, and a Partridge in a Pear "
                          + "Tree.\n"
                        + "\n"
                        + "On the fifth day of Christmas my true love gave to me: five Gold "
                          + "Rings, four Calling Birds, three French Hens, two Turtle Doves, and a "
                          + "Partridge in a Pear Tree.\n"
                        + "\n"
                        + "On the sixth day of Christmas my true love gave to me: six "
                          + "Geese-a-Laying, five Gold Rings, four Calling Birds, three French "
                          + "Hens, two Turtle Doves, and a Partridge in a Pear Tree.\n"
                        + "\n"
                        + "On the seventh day of Christmas my true love gave to me: seven "
                          + "Swans-a-Swimming, six Geese-a-Laying, five Gold Rings, four Calling "
                          + "Birds, three French Hens, two Turtle Doves, and a Partridge in a Pear "
                          + "Tree.\n"
                        + "\n"
                        + "On the eighth day of Christmas my true love gave to me: eight "
                          + "Maids-a-Milking, seven Swans-a-Swimming, six Geese-a-Laying, five Gold "
                          + "Rings, four Calling Birds, three French Hens, two Turtle Doves, and a "
                          + "Partridge in a Pear Tree.\n"
                        + "\n"
                        + "On the ninth day of Christmas my true love gave to me: nine Ladies "
                          + "Dancing, eight Maids-a-Milking, seven Swans-a-Swimming, six "
                          + "Geese-a-Laying, five Gold Rings, four Calling Birds, three French "
                          + "Hens, two Turtle Doves, and a Partridge in a Pear Tree.\n"
                        + "\n"
                        + "On the tenth day of Christmas my true love gave to me: ten "
                          + "Lords-a-Leaping, nine Ladies Dancing, eight Maids-a-Milking, seven "
                          + "Swans-a-Swimming, six Geese-a-Laying, five Gold Rings, four Calling "
                          + "Birds, three French Hens, two Turtle Doves, and a Partridge in a Pear "
                          + "Tree.\n"
                        + "\n"
                        + "On the eleventh day of Christmas my true love gave to me: eleven "
                          + "Pipers Piping, ten Lords-a-Leaping, nine Ladies Dancing, eight "
                          + "Maids-a-Milking, seven Swans-a-Swimming, six Geese-a-Laying, five Gold "
                          + "Rings, four Calling Birds, three French Hens, two Turtle Doves, and a "
                          + "Partridge in a Pear Tree.\n"
                        + "\n"
                        + "On the twelfth day of Christmas my true love gave to me: twelve "
                          + "Drummers Drumming, eleven Pipers Piping, ten Lords-a-Leaping, nine "
                          + "Ladies Dancing, eight Maids-a-Milking, seven Swans-a-Swimming, six "
                          + "Geese-a-Laying, five Gold Rings, four Calling Birds, three French "
                          + "Hens, two Turtle Doves, and a Partridge in a Pear Tree.\n");

    }

}
