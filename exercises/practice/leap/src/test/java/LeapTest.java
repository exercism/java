import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LeapTest {

    @Test
    @DisplayName("year not divisible by 4 in common year")
    public void yearNotDivisibleBy4InCommonYear() {
        assertThat(new Leap().isLeapYear(2015))
                .isEqualTo(false);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("year divisible by 2, not divisible by 4 in common year")
    public void yearDivisibleBy2NotDivisibleBy4InCommonYear() {
        assertThat(new Leap().isLeapYear(1970))
                .isEqualTo(false);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("year divisible by 4, not divisible by 100 in leap year")
    public void yearDivisibleBy4NotDivisibleBy100InLeapYear() {
        assertThat(new Leap().isLeapYear(1996))
                .isEqualTo(true);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("year divisible by 4 and 5 is still a leap year")
    public void yearDivisibleBy4And5IsStillALeapYear() {
        assertThat(new Leap().isLeapYear(1960))
                .isEqualTo(true);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("year divisible by 100, not divisible by 400 in common year")
    public void yearDivisibleBy100NotDivisibleBy400InCommonYear() {
        assertThat(new Leap().isLeapYear(2100))
                .isEqualTo(false);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("year divisible by 100 but not by 3 is still not a leap year")
    public void yearDivisibleBy100ButNotBy3IsStillNotALeapYear() {
        assertThat(new Leap().isLeapYear(1900))
                .isEqualTo(false);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("year divisible by 400 is leap year")
    public void yearDivisibleBy400IsLeapYear() {
        assertThat(new Leap().isLeapYear(2000))
                .isEqualTo(true);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("year divisible by 400 but not by 125 is still a leap year")
    public void yearDivisibleBy400ButNotBy125IsStillALeapYear() {
        assertThat(new Leap().isLeapYear(2400))
                .isEqualTo(true);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("year divisible by 200, not divisible by 400 in common year")
    public void yearDivisibleBy200NotDivisibleBy400InCommonYear() {
        assertThat(new Leap().isLeapYear(1800))
                .isEqualTo(false);
    }

}
