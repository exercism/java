import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class PokerTest {

    @Test
    @DisplayName("single hand always wins")
    public void singleHandAlwaysWins() {
        Poker poker = new Poker(List.of("4S 5S 7H 8D JC"));
        List<String> expected = List.of("4S 5S 7H 8D JC");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("highest card out of all hands wins")
    public void highestCardOutOfAllHandsWins() {
        Poker poker = new Poker(List.of(
                "4D 5S 6S 8D 3C",
                "2S 4C 7S 9H 10H",
                "3S 4S 5D 6H JH"
        ));
        List<String> expected = List.of("3S 4S 5D 6H JH");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a tie has multiple winners")
    public void aTieHasMultipleWinners() {
        Poker poker = new Poker(List.of(
                "4D 5S 6S 8D 3C",
                "2S 4C 7S 9H 10H",
                "3S 4S 5D 6H JH",
                "3H 4H 5C 6C JD"
        ));
        List<String> expected = List.of("3S 4S 5D 6H JH", "3H 4H 5C 6C JD");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple hands with the same high cards, tie compares next highest "
            + "ranked, down to last card")
    public void multipleHandsWithTheSameHighCardsTieComparesNextHighestRankedDown() {
        Poker poker = new Poker(List.of("3S 5H 6S 8D 7H", "2S 5D 6D 8C 7S"));
        List<String> expected = List.of("3S 5H 6S 8D 7H");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("winning high card hand also has the lowest card")
    public void winningHighCardHandAlsoHasTheLowestCard() {
        Poker poker = new Poker(List.of("2S 5H 6S 8D 7H", "3S 4D 6D 8C 7S"));
        List<String> expected = List.of("2S 5H 6S 8D 7H");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one pair beats high card")
    public void onePairBeatsHighCard() {
        Poker poker = new Poker(List.of("4S 5H 6C 8D KH", "2S 4H 6S 4D JH"));
        List<String> expected = List.of("2S 4H 6S 4D JH");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("highest pair wins")
    public void highestPairWins() {
        Poker poker = new Poker(List.of("4S 2H 6S 2D JH", "2S 4H 6C 4D JD"));
        List<String> expected = List.of("2S 4H 6C 4D JD");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands have the same pair, high card wins")
    public void bothHandsHaveTheSamePairHighCardWins() {
        Poker poker = new Poker(List.of("4H 4S AH JC 3D", "4C 4D AS 5D 6C"));
        List<String> expected = List.of("4H 4S AH JC 3D");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two pairs beats one pair")
    public void twoPairsBeatsOnePair() {
        Poker poker = new Poker(List.of("2S 8H 6S 8D JH", "4S 5H 4C 8C 5C"));
        List<String> expected = List.of("4S 5H 4C 8C 5C");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands have two pairs, highest ranked pair wins")
    public void bothHandsHaveTwoPairsHighestRankedPairWins() {
        Poker poker = new Poker(List.of("2S 8H 2D 8D 3H", "4S 5H 4C 8S 5D"));
        List<String> expected = List.of("2S 8H 2D 8D 3H");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands have two pairs, with the same highest ranked pair, tie goes to low pair")
    public void bothHandsHaveTwoPairsWithTheSameHighestRankedPairTieGoesToLowPair() {
        Poker poker = new Poker(List.of("2S QS 2C QD JH", "JD QH JS 8D QC"));
        List<String> expected = List.of("JD QH JS 8D QC");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands have two identically ranked pairs, tie goes to remaining card (kicker)")
    public void bothHandsHaveTwoIdenticallyRankedPairsTieGoesToRemainingCardKicke() {
        Poker poker = new Poker(List.of("JD QH JS 8D QC", "JS QS JC 2D QD"));
        List<String> expected = List.of("JD QH JS 8D QC");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands have two pairs that add to the same value, win goes to highest pair")
    public void bothHandsHaveTwoPairsThatAddToTheSameValueWinGoesToHighestPair() {
        Poker poker = new Poker(List.of("6S 6H 3S 3H AS", "7H 7S 2H 2S AC"));
        List<String> expected = List.of("7H 7S 2H 2S AC");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("two pairs first ranked by largest pair")
    public void twoPairsFirstRankedByLargestPair() {
        Poker poker = new Poker(List.of("5C 2S 5S 4H 4C", "6S 2S 6H 7C 2C"));
        List<String> expected = List.of("6S 2S 6H 7C 2C");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("three of a kind beats two pair")
    public void threeOfAKindBeatsTwoPair() {
        Poker poker = new Poker(List.of("2S 8H 2H 8D JH", "4S 5H 4C 8S 4H"));
        List<String> expected = List.of("4S 5H 4C 8S 4H");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands have three of a kind, tie goes to highest ranked triplet")
    public void bothHandsHaveThreeOfAKindTieGoesToHighestRankedTriplet() {
        Poker poker = new Poker(List.of("2S 2H 2C 8D JH", "4S AH AS 8C AD"));
        List<String> expected = List.of("4S AH AS 8C AD");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with multiple decks, two players can have same three of a kind, ties "
            + "go to highest remaining cards")
    public void withMultipleDecksTwoPlayersCanHaveSameThreeOfAKindTiesGoToHighest() {
        Poker poker = new Poker(List.of("5S AH AS 7C AD", "4S AH AS 8C AD"));
        List<String> expected = List.of("4S AH AS 8C AD");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a straight beats three of a kind")
    public void aStraightBeatsThreeOfAKind() {
        Poker poker = new Poker(List.of("4S 5H 4C 8D 4H", "3S 4D 2S 6D 5C"));
        List<String> expected = List.of("3S 4D 2S 6D 5C");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("aces can end a straight (10 J Q K A)")
    public void acesCanEndAStraight10JQKA() {
        Poker poker = new Poker(List.of("4S 5H 4C 8D 4H", "10D JH QS KD AC"));
        List<String> expected = List.of("10D JH QS KD AC");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("aces can start a straight (A 2 3 4 5)")
    public void acesCanStartAStraightA2345() {
        Poker poker = new Poker(List.of("4S 5H 4C 8D 4H", "4D AH 3S 2D 5C"));
        List<String> expected = List.of("4D AH 3S 2D 5C");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("aces cannot be in the middle of a straight (Q K A 2 3)")
    public void acesCannotBeInTheMiddleOfAStraightQKA23() {
        Poker poker = new Poker(List.of("2C 3D 7H 5H 2S", "QS KH AC 2D 3S"));
        List<String> expected = List.of("2C 3D 7H 5H 2S");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands with a straight, tie goes to highest ranked card")
    public void bothHandsWithAStraightTieGoesToHighestRankedCard() {
        Poker poker = new Poker(List.of("4S 6C 7S 8D 5H", "5S 7H 8S 9D 6H"));
        List<String> expected = List.of("5S 7H 8S 9D 6H");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("even though an ace is usually high, a 5-high straight is the lowest-scoring straight")
    public void evenThoughAnAceIsUsuallyHighA5HighStraightIsTheLowestScoringStrai() {
        Poker poker = new Poker(List.of("2H 3C 4D 5D 6H", "4S AH 3S 2D 5H"));
        List<String> expected = List.of("2H 3C 4D 5D 6H");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("flush beats a straight")
    public void flushBeatsAStraight() {
        Poker poker = new Poker(List.of("4C 6H 7D 8D 5H", "2S 4S 5S 6S 7S"));
        List<String> expected = List.of("2S 4S 5S 6S 7S");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands have a flush, tie goes to high card, down to the last one if necessary")
    public void bothHandsHaveAFlushTieGoesToHighCardDownToTheLastOneIfNecessary() {
        Poker poker = new Poker(List.of("2H 7H 8H 9H 6H", "3S 5S 6S 7S 8S"));
        List<String> expected = List.of("2H 7H 8H 9H 6H");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full house beats a flush")
    public void fullHouseBeatsAFlush() {
        Poker poker = new Poker(List.of("3H 6H 7H 8H 5H", "4S 5H 4C 5D 4H"));
        List<String> expected = List.of("4S 5H 4C 5D 4H");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands have a full house, tie goes to highest-ranked triplet")
    public void bothHandsHaveAFullHouseTieGoesToHighestRankedTriplet() {
        Poker poker = new Poker(List.of("4H 4S 4D 9S 9D", "5H 5S 5D 8S 8D"));
        List<String> expected = List.of("5H 5S 5D 8S 8D");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with multiple decks, both hands have a full house with the same "
            + "triplet, tie goes to the pair")
    public void withMultipleDecksBothHandsHaveAFullHouseWithTheSameTripletTieGoes() {
        Poker poker = new Poker(List.of("5H 5S 5D 9S 9D", "5H 5S 5D 8S 8D"));
        List<String> expected = List.of("5H 5S 5D 9S 9D");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("four of a kind beats a full house")
    public void fourOfAKindBeatsAFullHouse() {
        Poker poker = new Poker(List.of("4S 5H 4D 5D 4H", "3S 3H 2S 3D 3C"));
        List<String> expected = List.of("3S 3H 2S 3D 3C");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands have four of a kind, tie goes to high quad")
    public void bothHandsHaveFourOfAKindTieGoesToHighQuad() {
        Poker poker = new Poker(List.of("2S 2H 2C 8D 2D", "4S 5H 5S 5D 5C"));
        List<String> expected = List.of("4S 5H 5S 5D 5C");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("with multiple decks, both hands with identical four of a kind, tie "
            + "determined by kicker")
    public void withMultipleDecksBothHandsWithIdenticalFourOfAKindTieDeterminedBy() {
        Poker poker = new Poker(List.of("3S 3H 2S 3D 3C", "3S 3H 4S 3D 3C"));
        List<String> expected = List.of("3S 3H 4S 3D 3C");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("straight flush beats four of a kind")
    public void straightFlushBeatsFourOfAKind() {
        Poker poker = new Poker(List.of("4S 5H 5S 5D 5C", "7S 8S 9S 6S 10S"));
        List<String> expected = List.of("7S 8S 9S 6S 10S");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("aces can end a straight flush (10 J Q K A)")
    public void acesCanEndAStraightFlush10JQKA() {
        Poker poker = new Poker(List.of("KC AH AS AD AC", "10C JC QC KC AC"));
        List<String> expected = List.of("10C JC QC KC AC");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("aces can start a straight flush (A 2 3 4 5)")
    public void acesCanStartAStraightFlushA2345() {
        Poker poker = new Poker(List.of("KS AH AS AD AC", "4H AH 3H 2H 5H"));
        List<String> expected = List.of("4H AH 3H 2H 5H");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("aces cannot be in the middle of a straight flush (Q K A 2 3)")
    public void acesCannotBeInTheMiddleOfAStraightFlushQKA23() {
        Poker poker = new Poker(List.of("2C AC QC 10C KC", "QH KH AH 2H 3H"));
        List<String> expected = List.of("2C AC QC 10C KC");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("both hands have a straight flush, tie goes to highest-ranked card")
    public void bothHandsHaveAStraightFlushTieGoesToHighestRankedCard() {
        Poker poker = new Poker(List.of("4H 6H 7H 8H 5H", "5S 7S 8S 9S 6S"));
        List<String> expected = List.of("5S 7S 8S 9S 6S");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("even though an ace is usually high, a 5-high straight flush is the "
            + "lowest-scoring straight flush")
    public void evenThoughAnAceIsUsuallyHighA5HighStraightFlushIsTheLowestScoring() {
        Poker poker = new Poker(List.of("2H 3H 4H 5H 6H", "4D AD 3D 2D 5D"));
        List<String> expected = List.of("2H 3H 4H 5H 6H");
        assertThat(poker.getBestHands()).containsExactlyInAnyOrderElementsOf(expected);
    }

}
