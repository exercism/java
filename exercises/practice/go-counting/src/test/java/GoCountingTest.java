import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.awt.Point;
import java.util.Map;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class GoCountingTest {

    @Test
    @DisplayName("Black corner territory on 5x5 board")
    public void blackCornerTerritoryOn5x5Board() {
        GoCounting gocounting = new GoCounting(
                "  B  \n" +
                " B B \n" +
                "B W B\n" +
                " W W \n" +
                "  W  \n");
        assertThat(gocounting.getTerritoryOwner(0, 1)).isEqualTo(Player.BLACK);
        assertThat(gocounting.getTerritory(0, 1)).isEqualTo(Set.of(new Point(0, 0), new Point(0, 1), new Point(1, 0)));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("White center territory on 5x5 board")
    public void whiteCenterTerritoryOn5x5Board() {
        GoCounting gocounting = new GoCounting(
                "  B  \n" +
                " B B \n" +
                "B W B\n" +
                " W W \n" +
                "  W  \n");
        assertThat(gocounting.getTerritoryOwner(2, 3)).isEqualTo(Player.WHITE);
        assertThat(gocounting.getTerritory(2, 3)).isEqualTo(Set.of(new Point(2, 3)));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Open corner territory on 5x5 board")
    public void openCornerTerritoryOn5x5Board() {
        GoCounting gocounting = new GoCounting(
                "  B  \n" +
                " B B \n" +
                "B W B\n" +
                " W W \n" +
                "  W  \n");
        assertThat(gocounting.getTerritoryOwner(1, 4)).isEqualTo(Player.NONE);
        assertThat(gocounting.getTerritory(1, 4)).isEqualTo(Set.of(new Point(0, 3), new Point(0, 4), new Point(1, 4)));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("A stone and not a territory on 5x5 board")
    public void aStoneAndNotATerritoryOn5x5Board() {
        GoCounting gocounting = new GoCounting(
                "  B  \n" +
                " B B \n" +
                "B W B\n" +
                " W W \n" +
                "  W  \n");
        assertThat(gocounting.getTerritoryOwner(1, 1)).isEqualTo(Player.NONE);
        assertThat(gocounting.getTerritory(1, 1)).isEqualTo(Set.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Invalid because X is too low for 5x5 board")
    public void invalidBecauseXIsTooLowFor5x5Board() {
        GoCounting gocounting = new GoCounting(
                "  B  \n" +
                " B B \n" +
                "B W B\n" +
                " W W \n" +
                "  W  \n");
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> gocounting.getTerritory(-1, 1))
                .withMessage("Invalid coordinate");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Invalid because X is too high for 5x5 board")
    public void invalidBecauseXIsTooHighFor5x5Board() {
        GoCounting gocounting = new GoCounting(
                "  B  \n" +
                " B B \n" +
                "B W B\n" +
                " W W \n" +
                "  W  \n");
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> gocounting.getTerritory(5, 1))
                .withMessage("Invalid coordinate");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Invalid because Y is too low for 5x5 board")
    public void invalidBecauseYIsTooLowFor5x5Board() {
        GoCounting gocounting = new GoCounting(
                "  B  \n" +
                " B B \n" +
                "B W B\n" +
                " W W \n" +
                "  W  \n");
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> gocounting.getTerritory(1, -1))
                .withMessage("Invalid coordinate");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Invalid because Y is too high for 5x5 board")
    public void invalidBecauseYIsTooHighFor5x5Board() {
        GoCounting gocounting = new GoCounting(
                "  B  \n" +
                " B B \n" +
                "B W B\n" +
                " W W \n" +
                "  W  \n");
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> gocounting.getTerritory(1, 5))
                .withMessage("Invalid coordinate");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("One territory is the whole board")
    public void oneTerritoryIsTheWholeBoard() {
        GoCounting gocounting = new GoCounting(" ");
        Set<Point> territoryBlack = Set.of();
        Set<Point> territoryWhite = Set.of();
        Set<Point> territoryNone = Set.of(new Point(0, 0));
        Map<Player, Set<Point>> expected = Map.of(
                Player.BLACK, territoryBlack,
                Player.WHITE, territoryWhite,
                Player.NONE, territoryNone
        );
        assertThat(gocounting.getTerritories()).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Two territory rectangular board")
    public void twoTerritoryRectangularBoard() {
        GoCounting gocounting = new GoCounting(
                " BW \n" +
                " BW \n");
        Set<Point> territoryBlack = Set.of(new Point(0, 0), new Point(0, 1));
        Set<Point> territoryWhite = Set.of(new Point(3, 0), new Point(3, 1));
        Set<Point> territoryNone = Set.of();
        Map<Player, Set<Point>> expected = Map.of(
                Player.BLACK, territoryBlack,
                Player.WHITE, territoryWhite,
                Player.NONE, territoryNone
        );
        assertThat(gocounting.getTerritories()).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Two region rectangular board")
    public void twoRegionRectangularBoard() {
        GoCounting gocounting = new GoCounting(" B ");
        Set<Point> territoryBlack = Set.of(new Point(0, 0), new Point(2, 0));
        Set<Point> territoryWhite = Set.of();
        Set<Point> territoryNone = Set.of();
        Map<Player, Set<Point>> expected = Map.of(
                Player.BLACK, territoryBlack,
                Player.WHITE, territoryWhite,
                Player.NONE, territoryNone
        );
        assertThat(gocounting.getTerritories()).isEqualTo(expected);
    }

}
