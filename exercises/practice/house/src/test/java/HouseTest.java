import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class HouseTest {

    private House house;

    @BeforeEach
    public void setUp() {
        house = new House();
    }

    @Test
    @DisplayName("verse one - the house that jack built")
    public void verseOneTheHouseThatJackBuilt() {

        assertThat(house.verse(1))
                .isEqualTo("This is the house that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse two - the malt that lay")
    public void verseTwoTheMaltThatLay() {

        assertThat(house.verse(2))
                .isEqualTo("This is the malt that lay in the house that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse three - the rat that ate")
    public void verseThreeTheRatThatAte() {

        assertThat(house.verse(3))
                .isEqualTo("This is the rat that ate the malt that lay in the house that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse four - the cat that killed")
    public void verseFourTheCatThatKilled() {

        assertThat(house.verse(4))
                .isEqualTo("This is the cat that killed the rat that ate the malt that lay in the "
                          + "house that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse five - the dog that worried")
    public void verseFiveTheDogThatWorried() {

        assertThat(house.verse(5))
                .isEqualTo("This is the dog that worried the cat that killed the rat that ate the "
                          + "malt that lay in the house that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse six - the cow with the crumpled horn")
    public void verseSixTheCowWithTheCrumpledHorn() {

        assertThat(house.verse(6))
                .isEqualTo("This is the cow with the crumpled horn that tossed the dog that "
                          + "worried the cat that killed the rat that ate the malt that lay in the "
                          + "house that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse seven - the maiden all forlorn")
    public void verseSevenTheMaidenAllForlorn() {

        assertThat(house.verse(7))
                .isEqualTo("This is the maiden all forlorn that milked the cow with the crumpled "
                          + "horn that tossed the dog that worried the cat that killed the rat that "
                          + "ate the malt that lay in the house that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse eight - the man all tattered and torn")
    public void verseEightTheManAllTatteredAndTorn() {

        assertThat(house.verse(8))
                .isEqualTo("This is the man all tattered and torn that kissed the maiden all "
                          + "forlorn that milked the cow with the crumpled horn that tossed the dog "
                          + "that worried the cat that killed the rat that ate the malt that lay in "
                          + "the house that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse nine - the priest all shaven and shorn")
    public void verseNineThePriestAllShavenAndShorn() {

        assertThat(house.verse(9))
                .isEqualTo("This is the priest all shaven and shorn that married the man all "
                          + "tattered and torn that kissed the maiden all forlorn that milked the "
                          + "cow with the crumpled horn that tossed the dog that worried the cat "
                          + "that killed the rat that ate the malt that lay in the house that Jack "
                          + "built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse 10 - the rooster that crowed in the morn")
    public void verse10TheRoosterThatCrowedInTheMorn() {

        assertThat(house.verse(10))
                .isEqualTo("This is the rooster that crowed in the morn that woke the priest all "
                          + "shaven and shorn that married the man all tattered and torn that "
                          + "kissed the maiden all forlorn that milked the cow with the crumpled "
                          + "horn that tossed the dog that worried the cat that killed the rat that "
                          + "ate the malt that lay in the house that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse 11 - the farmer sowing his corn")
    public void verse11TheFarmerSowingHisCorn() {

        assertThat(house.verse(11))
                .isEqualTo("This is the farmer sowing his corn that kept the rooster that crowed "
                          + "in the morn that woke the priest all shaven and shorn that married the "
                          + "man all tattered and torn that kissed the maiden all forlorn that "
                          + "milked the cow with the crumpled horn that tossed the dog that worried "
                          + "the cat that killed the rat that ate the malt that lay in the house "
                          + "that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("verse 12 - the horse and the hound and the horn")
    public void verse12TheHorseAndTheHoundAndTheHorn() {

        assertThat(house.verse(12))
                .isEqualTo("This is the horse and the hound and the horn that belonged to the "
                          + "farmer sowing his corn that kept the rooster that crowed in the morn "
                          + "that woke the priest all shaven and shorn that married the man all "
                          + "tattered and torn that kissed the maiden all forlorn that milked the "
                          + "cow with the crumpled horn that tossed the dog that worried the cat "
                          + "that killed the rat that ate the malt that lay in the house that Jack "
                          + "built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple verses")
    public void multipleVerses() {

        assertThat(house.verses(4, 8))
                .isEqualTo("This is the cat that killed the rat that ate the malt that lay in the "
                          + "house that Jack built."
                        + "\n"
                        + "This is the dog that worried the cat that killed the rat that ate the "
                          + "malt that lay in the house that Jack built."
                        + "\n"
                        + "This is the cow with the crumpled horn that tossed the dog that "
                          + "worried the cat that killed the rat that ate the malt that lay in the "
                          + "house that Jack built."
                        + "\n"
                        + "This is the maiden all forlorn that milked the cow with the crumpled "
                          + "horn that tossed the dog that worried the cat that killed the rat that "
                          + "ate the malt that lay in the house that Jack built."
                        + "\n"
                        + "This is the man all tattered and torn that kissed the maiden all "
                          + "forlorn that milked the cow with the crumpled horn that tossed the dog "
                          + "that worried the cat that killed the rat that ate the malt that lay in "
                          + "the house that Jack built.");

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full rhyme")
    public void fullRhyme() {

        assertThat(house.sing())
                .isEqualTo("This is the house that Jack built."
                        + "\n"
                        + "This is the malt that lay in the house that Jack built."
                        + "\n"
                        + "This is the rat that ate the malt that lay in the house that Jack built."
                        + "\n"
                        + "This is the cat that killed the rat that ate the malt that lay in the "
                          + "house that Jack built."
                        + "\n"
                        + "This is the dog that worried the cat that killed the rat that ate the "
                          + "malt that lay in the house that Jack built."
                        + "\n"
                        + "This is the cow with the crumpled horn that tossed the dog that "
                          + "worried the cat that killed the rat that ate the malt that lay in the "
                          + "house that Jack built."
                        + "\n"
                        + "This is the maiden all forlorn that milked the cow with the crumpled "
                          + "horn that tossed the dog that worried the cat that killed the rat that "
                          + "ate the malt that lay in the house that Jack built."
                        + "\n"
                        + "This is the man all tattered and torn that kissed the maiden all "
                          + "forlorn that milked the cow with the crumpled horn that tossed the dog "
                          + "that worried the cat that killed the rat that ate the malt that lay in "
                          + "the house that Jack built."
                        + "\n"
                        + "This is the priest all shaven and shorn that married the man all "
                          + "tattered and torn that kissed the maiden all forlorn that milked the "
                          + "cow with the crumpled horn that tossed the dog that worried the cat "
                          + "that killed the rat that ate the malt that lay in the house that Jack "
                          + "built."
                        + "\n"
                        + "This is the rooster that crowed in the morn that woke the priest all "
                          + "shaven and shorn that married the man all tattered and torn that "
                          + "kissed the maiden all forlorn that milked the cow with the crumpled "
                          + "horn that tossed the dog that worried the cat that killed the rat that "
                          + "ate the malt that lay in the house that Jack built."
                        + "\n"
                        + "This is the farmer sowing his corn that kept the rooster that crowed "
                          + "in the morn that woke the priest all shaven and shorn that married the "
                          + "man all tattered and torn that kissed the maiden all forlorn that "
                          + "milked the cow with the crumpled horn that tossed the dog that worried "
                          + "the cat that killed the rat that ate the malt that lay in the house "
                          + "that Jack built."
                        + "\n"
                        + "This is the horse and the hound and the horn that belonged to the "
                          + "farmer sowing his corn that kept the rooster that crowed in the morn "
                          + "that woke the priest all shaven and shorn that married the man all "
                          + "tattered and torn that kissed the maiden all forlorn that milked the "
                          + "cow with the crumpled horn that tossed the dog that worried the cat "
                          + "that killed the rat that ate the malt that lay in the house that Jack "
                          + "built.");

    }

}
