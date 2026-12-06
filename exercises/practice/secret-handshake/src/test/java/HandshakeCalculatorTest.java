import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class HandshakeCalculatorTest {

    @Test
    @DisplayName("wink for 1")
    public void winkFor1() {
        assertThat(new HandshakeCalculator().calculateHandshake(1))
                .containsExactly(Signal.WINK);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("double blink for 10")
    public void doubleBlinkFor10() {
        assertThat(new HandshakeCalculator().calculateHandshake(2))
                .containsExactly(Signal.DOUBLE_BLINK);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("close your eyes for 100")
    public void closeYourEyesFor100() {
        assertThat(new HandshakeCalculator().calculateHandshake(4))
                .containsExactly(Signal.CLOSE_YOUR_EYES);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("jump for 1000")
    public void jumpFor1000() {
        assertThat(new HandshakeCalculator().calculateHandshake(8))
                .containsExactly(Signal.JUMP);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("combine two actions")
    public void combineTwoActions() {
        assertThat(new HandshakeCalculator().calculateHandshake(3))
                .containsExactly(Signal.WINK, Signal.DOUBLE_BLINK);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reverse two actions")
    public void reverseTwoActions() {
        assertThat(new HandshakeCalculator().calculateHandshake(19))
                .containsExactly(Signal.DOUBLE_BLINK, Signal.WINK);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reversing one action gives the same action")
    public void reversingOneActionGivesTheSameAction() {
        assertThat(new HandshakeCalculator().calculateHandshake(24))
                .containsExactly(Signal.JUMP);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reversing no actions still gives no actions")
    public void reversingNoActionsStillGivesNoActions() {
        assertThat(new HandshakeCalculator().calculateHandshake(16))
                .isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("all possible actions")
    public void allPossibleActions() {
        assertThat(new HandshakeCalculator().calculateHandshake(15))
                .containsExactly(
                        Signal.WINK,
                        Signal.DOUBLE_BLINK,
                        Signal.CLOSE_YOUR_EYES,
                        Signal.JUMP);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reverse all possible actions")
    public void reverseAllPossibleActions() {
        assertThat(new HandshakeCalculator().calculateHandshake(31))
                .containsExactly(
                        Signal.JUMP,
                        Signal.CLOSE_YOUR_EYES,
                        Signal.DOUBLE_BLINK,
                        Signal.WINK);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("do nothing for zero")
    public void doNothingForZero() {
        assertThat(new HandshakeCalculator().calculateHandshake(0))
                .isEmpty();
    }

}
