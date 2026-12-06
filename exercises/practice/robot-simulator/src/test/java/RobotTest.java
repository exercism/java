import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RobotTest {

    @Test
    @DisplayName("Create robot -> at origin facing north")
    public void createRobotAtOriginFacingNorth() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.NORTH);
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.NORTH);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Create robot -> at negative position facing south")
    public void createRobotAtNegativePositionFacingSouth() {
        Robot robot = new Robot(new GridPosition(-1, -1), Orientation.SOUTH);
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(-1, -1));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.SOUTH);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Rotating clockwise -> changes north to east")
    public void rotatingClockwiseChangesNorthToEast() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.NORTH);
        robot.turnRight();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.EAST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Rotating clockwise -> changes east to south")
    public void rotatingClockwiseChangesEastToSouth() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.EAST);
        robot.turnRight();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.SOUTH);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Rotating clockwise -> changes south to west")
    public void rotatingClockwiseChangesSouthToWest() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.SOUTH);
        robot.turnRight();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.WEST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Rotating clockwise -> changes west to north")
    public void rotatingClockwiseChangesWestToNorth() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.WEST);
        robot.turnRight();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.NORTH);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Rotating counter-clockwise -> changes north to west")
    public void rotatingCounterClockwiseChangesNorthToWest() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.NORTH);
        robot.turnLeft();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.WEST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Rotating counter-clockwise -> changes west to south")
    public void rotatingCounterClockwiseChangesWestToSouth() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.WEST);
        robot.turnLeft();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.SOUTH);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Rotating counter-clockwise -> changes south to east")
    public void rotatingCounterClockwiseChangesSouthToEast() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.SOUTH);
        robot.turnLeft();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.EAST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Rotating counter-clockwise -> changes east to north")
    public void rotatingCounterClockwiseChangesEastToNorth() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.EAST);
        robot.turnLeft();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.NORTH);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Moving forward one -> facing north increments Y")
    public void movingForwardOneFacingNorthIncrementsY() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.NORTH);
        robot.advance();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, 1));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.NORTH);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Moving forward one -> facing south decrements Y")
    public void movingForwardOneFacingSouthDecrementsY() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.SOUTH);
        robot.advance();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(0, -1));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.SOUTH);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Moving forward one -> facing east increments X")
    public void movingForwardOneFacingEastIncrementsX() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.EAST);
        robot.advance();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(1, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.EAST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Moving forward one -> facing west decrements X")
    public void movingForwardOneFacingWestDecrementsX() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.WEST);
        robot.advance();
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(-1, 0));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.WEST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Follow series of instructions -> moving east and north from README")
    public void followSeriesOfInstructionsMovingEastAndNorthFromReadme() {
        Robot robot = new Robot(new GridPosition(7, 3), Orientation.NORTH);
        robot.simulate("RAALAL");
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(9, 4));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.WEST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Follow series of instructions -> moving west and north")
    public void followSeriesOfInstructionsMovingWestAndNorth() {
        Robot robot = new Robot(new GridPosition(0, 0), Orientation.NORTH);
        robot.simulate("LAAARALA");
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(-4, 1));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.WEST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Follow series of instructions -> moving west and south")
    public void followSeriesOfInstructionsMovingWestAndSouth() {
        Robot robot = new Robot(new GridPosition(2, -7), Orientation.EAST);
        robot.simulate("RRAAAAALA");
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(-3, -8));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.SOUTH);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Follow series of instructions -> moving east and north")
    public void followSeriesOfInstructionsMovingEastAndNorth() {
        Robot robot = new Robot(new GridPosition(8, 4), Orientation.SOUTH);
        robot.simulate("LAAARRRALLLL");
        assertThat(robot.getGridPosition()).isEqualTo(new GridPosition(11, 5));
        assertThat(robot.getOrientation()).isEqualTo(Orientation.NORTH);
    }

}
