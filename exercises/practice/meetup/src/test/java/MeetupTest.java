import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

public class MeetupTest {

    @Test
    @DisplayName("when teenth Monday is the 13th, the first day of the teenth week")
    public void whenTeenthMondayIsThe13thTheFirstDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 5, 13);
        Meetup meetup = new Meetup(5, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Monday is the 19th, the last day of the teenth week")
    public void whenTeenthMondayIsThe19thTheLastDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 8, 19);
        Meetup meetup = new Meetup(8, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Monday is some day in the middle of the teenth week")
    public void whenTeenthMondayIsSomeDayInTheMiddleOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 9, 16);
        Meetup meetup = new Meetup(9, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Tuesday is the 19th, the last day of the teenth week")
    public void whenTeenthTuesdayIsThe19thTheLastDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 3, 19);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Tuesday is some day in the middle of the teenth week")
    public void whenTeenthTuesdayIsSomeDayInTheMiddleOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 16);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Tuesday is the 13th, the first day of the teenth week")
    public void whenTeenthTuesdayIsThe13thTheFirstDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 8, 13);
        Meetup meetup = new Meetup(8, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Wednesday is some day in the middle of the teenth week")
    public void whenTeenthWednesdayIsSomeDayInTheMiddleOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 1, 16);
        Meetup meetup = new Meetup(1, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Wednesday is the 13th, the first day of the teenth week")
    public void whenTeenthWednesdayIsThe13thTheFirstDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 2, 13);
        Meetup meetup = new Meetup(2, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Wednesday is the 19th, the last day of the teenth week")
    public void whenTeenthWednesdayIsThe19thTheLastDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 6, 19);
        Meetup meetup = new Meetup(6, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Thursday is some day in the middle of the teenth week")
    public void whenTeenthThursdayIsSomeDayInTheMiddleOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 5, 16);
        Meetup meetup = new Meetup(5, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Thursday is the 13th, the first day of the teenth week")
    public void whenTeenthThursdayIsThe13thTheFirstDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 6, 13);
        Meetup meetup = new Meetup(6, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Thursday is the 19th, the last day of the teenth week")
    public void whenTeenthThursdayIsThe19thTheLastDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 9, 19);
        Meetup meetup = new Meetup(9, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Friday is the 19th, the last day of the teenth week")
    public void whenTeenthFridayIsThe19thTheLastDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 19);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Friday is some day in the middle of the teenth week")
    public void whenTeenthFridayIsSomeDayInTheMiddleOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 8, 16);
        Meetup meetup = new Meetup(8, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Friday is the 13th, the first day of the teenth week")
    public void whenTeenthFridayIsThe13thTheFirstDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 9, 13);
        Meetup meetup = new Meetup(9, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Saturday is some day in the middle of the teenth week")
    public void whenTeenthSaturdayIsSomeDayInTheMiddleOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 2, 16);
        Meetup meetup = new Meetup(2, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Saturday is the 13th, the first day of the teenth week")
    public void whenTeenthSaturdayIsThe13thTheFirstDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 13);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Saturday is the 19th, the last day of the teenth week")
    public void whenTeenthSaturdayIsThe19thTheLastDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 10, 19);
        Meetup meetup = new Meetup(10, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Sunday is the 19th, the last day of the teenth week")
    public void whenTeenthSundayIsThe19thTheLastDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 5, 19);
        Meetup meetup = new Meetup(5, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Sunday is some day in the middle of the teenth week")
    public void whenTeenthSundayIsSomeDayInTheMiddleOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 6, 16);
        Meetup meetup = new Meetup(6, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when teenth Sunday is the 13th, the first day of the teenth week")
    public void whenTeenthSundayIsThe13thTheFirstDayOfTheTeenthWeek() {
        LocalDate expected = LocalDate.of(2013, 10, 13);
        Meetup meetup = new Meetup(10, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.TEENTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Monday is some day in the middle of the first week")
    public void whenFirstMondayIsSomeDayInTheMiddleOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 3, 4);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Monday is the 1st, the first day of the first week")
    public void whenFirstMondayIsThe1stTheFirstDayOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 1);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Tuesday is the 7th, the last day of the first week")
    public void whenFirstTuesdayIsThe7thTheLastDayOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 5, 7);
        Meetup meetup = new Meetup(5, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Tuesday is some day in the middle of the first week")
    public void whenFirstTuesdayIsSomeDayInTheMiddleOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 6, 4);
        Meetup meetup = new Meetup(6, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Wednesday is some day in the middle of the first week")
    public void whenFirstWednesdayIsSomeDayInTheMiddleOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 7, 3);
        Meetup meetup = new Meetup(7, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Wednesday is the 7th, the last day of the first week")
    public void whenFirstWednesdayIsThe7thTheLastDayOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 8, 7);
        Meetup meetup = new Meetup(8, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Thursday is some day in the middle of the first week")
    public void whenFirstThursdayIsSomeDayInTheMiddleOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 9, 5);
        Meetup meetup = new Meetup(9, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Thursday is another day in the middle of the first week")
    public void whenFirstThursdayIsAnotherDayInTheMiddleOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 10, 3);
        Meetup meetup = new Meetup(10, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Friday is the 1st, the first day of the first week")
    public void whenFirstFridayIsThe1stTheFirstDayOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 11, 1);
        Meetup meetup = new Meetup(11, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Friday is some day in the middle of the first week")
    public void whenFirstFridayIsSomeDayInTheMiddleOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 12, 6);
        Meetup meetup = new Meetup(12, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Saturday is some day in the middle of the first week")
    public void whenFirstSaturdayIsSomeDayInTheMiddleOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 1, 5);
        Meetup meetup = new Meetup(1, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Saturday is another day in the middle of the first week")
    public void whenFirstSaturdayIsAnotherDayInTheMiddleOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 2, 2);
        Meetup meetup = new Meetup(2, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Sunday is some day in the middle of the first week")
    public void whenFirstSundayIsSomeDayInTheMiddleOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 3, 3);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Sunday is the 7th, the last day of the first week")
    public void whenFirstSundayIsThe7thTheLastDayOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 7);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Monday is some day in the middle of the second week")
    public void whenSecondMondayIsSomeDayInTheMiddleOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 3, 11);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Monday is the 8th, the first day of the second week")
    public void whenSecondMondayIsThe8thTheFirstDayOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 8);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Tuesday is the 14th, the last day of the second week")
    public void whenSecondTuesdayIsThe14thTheLastDayOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 5, 14);
        Meetup meetup = new Meetup(5, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Tuesday is some day in the middle of the second week")
    public void whenSecondTuesdayIsSomeDayInTheMiddleOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 6, 11);
        Meetup meetup = new Meetup(6, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Wednesday is some day in the middle of the second week")
    public void whenSecondWednesdayIsSomeDayInTheMiddleOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 7, 10);
        Meetup meetup = new Meetup(7, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Wednesday is the 14th, the last day of the second week")
    public void whenSecondWednesdayIsThe14thTheLastDayOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 8, 14);
        Meetup meetup = new Meetup(8, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Thursday is some day in the middle of the second week")
    public void whenSecondThursdayIsSomeDayInTheMiddleOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 9, 12);
        Meetup meetup = new Meetup(9, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Thursday is another day in the middle of the second week")
    public void whenSecondThursdayIsAnotherDayInTheMiddleOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 10, 10);
        Meetup meetup = new Meetup(10, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Friday is the 8th, the first day of the second week")
    public void whenSecondFridayIsThe8thTheFirstDayOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 11, 8);
        Meetup meetup = new Meetup(11, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Friday is some day in the middle of the second week")
    public void whenSecondFridayIsSomeDayInTheMiddleOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 12, 13);
        Meetup meetup = new Meetup(12, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Saturday is some day in the middle of the second week")
    public void whenSecondSaturdayIsSomeDayInTheMiddleOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 1, 12);
        Meetup meetup = new Meetup(1, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Saturday is another day in the middle of the second week")
    public void whenSecondSaturdayIsAnotherDayInTheMiddleOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 2, 9);
        Meetup meetup = new Meetup(2, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Sunday is some day in the middle of the second week")
    public void whenSecondSundayIsSomeDayInTheMiddleOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 3, 10);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when second Sunday is the 14th, the last day of the second week")
    public void whenSecondSundayIsThe14thTheLastDayOfTheSecondWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 14);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.SECOND))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Monday is some day in the middle of the third week")
    public void whenThirdMondayIsSomeDayInTheMiddleOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 3, 18);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Monday is the 15th, the first day of the third week")
    public void whenThirdMondayIsThe15thTheFirstDayOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 15);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Tuesday is the 21st, the last day of the third week")
    public void whenThirdTuesdayIsThe21stTheLastDayOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 5, 21);
        Meetup meetup = new Meetup(5, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Tuesday is some day in the middle of the third week")
    public void whenThirdTuesdayIsSomeDayInTheMiddleOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 6, 18);
        Meetup meetup = new Meetup(6, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Wednesday is some day in the middle of the third week")
    public void whenThirdWednesdayIsSomeDayInTheMiddleOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 7, 17);
        Meetup meetup = new Meetup(7, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Wednesday is the 21st, the last day of the third week")
    public void whenThirdWednesdayIsThe21stTheLastDayOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 8, 21);
        Meetup meetup = new Meetup(8, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Thursday is some day in the middle of the third week")
    public void whenThirdThursdayIsSomeDayInTheMiddleOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 9, 19);
        Meetup meetup = new Meetup(9, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Thursday is another day in the middle of the third week")
    public void whenThirdThursdayIsAnotherDayInTheMiddleOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 10, 17);
        Meetup meetup = new Meetup(10, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Friday is the 15th, the first day of the third week")
    public void whenThirdFridayIsThe15thTheFirstDayOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 11, 15);
        Meetup meetup = new Meetup(11, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Friday is some day in the middle of the third week")
    public void whenThirdFridayIsSomeDayInTheMiddleOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 12, 20);
        Meetup meetup = new Meetup(12, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Saturday is some day in the middle of the third week")
    public void whenThirdSaturdayIsSomeDayInTheMiddleOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 1, 19);
        Meetup meetup = new Meetup(1, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Saturday is another day in the middle of the third week")
    public void whenThirdSaturdayIsAnotherDayInTheMiddleOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 2, 16);
        Meetup meetup = new Meetup(2, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Sunday is some day in the middle of the third week")
    public void whenThirdSundayIsSomeDayInTheMiddleOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 3, 17);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when third Sunday is the 21st, the last day of the third week")
    public void whenThirdSundayIsThe21stTheLastDayOfTheThirdWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 21);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.THIRD))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Monday is some day in the middle of the fourth week")
    public void whenFourthMondayIsSomeDayInTheMiddleOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 3, 25);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Monday is the 22nd, the first day of the fourth week")
    public void whenFourthMondayIsThe22ndTheFirstDayOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 22);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Tuesday is the 28th, the last day of the fourth week")
    public void whenFourthTuesdayIsThe28thTheLastDayOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 5, 28);
        Meetup meetup = new Meetup(5, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Tuesday is some day in the middle of the fourth week")
    public void whenFourthTuesdayIsSomeDayInTheMiddleOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 6, 25);
        Meetup meetup = new Meetup(6, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Wednesday is some day in the middle of the fourth week")
    public void whenFourthWednesdayIsSomeDayInTheMiddleOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 7, 24);
        Meetup meetup = new Meetup(7, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Wednesday is the 28th, the last day of the fourth week")
    public void whenFourthWednesdayIsThe28thTheLastDayOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 8, 28);
        Meetup meetup = new Meetup(8, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Thursday is some day in the middle of the fourth week")
    public void whenFourthThursdayIsSomeDayInTheMiddleOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 9, 26);
        Meetup meetup = new Meetup(9, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Thursday is another day in the middle of the fourth week")
    public void whenFourthThursdayIsAnotherDayInTheMiddleOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 10, 24);
        Meetup meetup = new Meetup(10, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Friday is the 22nd, the first day of the fourth week")
    public void whenFourthFridayIsThe22ndTheFirstDayOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 11, 22);
        Meetup meetup = new Meetup(11, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Friday is some day in the middle of the fourth week")
    public void whenFourthFridayIsSomeDayInTheMiddleOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 12, 27);
        Meetup meetup = new Meetup(12, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Saturday is some day in the middle of the fourth week")
    public void whenFourthSaturdayIsSomeDayInTheMiddleOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 1, 26);
        Meetup meetup = new Meetup(1, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Saturday is another day in the middle of the fourth week")
    public void whenFourthSaturdayIsAnotherDayInTheMiddleOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 2, 23);
        Meetup meetup = new Meetup(2, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Sunday is some day in the middle of the fourth week")
    public void whenFourthSundayIsSomeDayInTheMiddleOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 3, 24);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when fourth Sunday is the 28th, the last day of the fourth week")
    public void whenFourthSundayIsThe28thTheLastDayOfTheFourthWeek() {
        LocalDate expected = LocalDate.of(2013, 4, 28);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.FOURTH))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Monday in a month with four Mondays")
    public void lastMondayInAMonthWithFourMondays() {
        LocalDate expected = LocalDate.of(2013, 3, 25);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Monday in a month with five Mondays")
    public void lastMondayInAMonthWithFiveMondays() {
        LocalDate expected = LocalDate.of(2013, 4, 29);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.MONDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Tuesday in a month with four Tuesdays")
    public void lastTuesdayInAMonthWithFourTuesdays() {
        LocalDate expected = LocalDate.of(2013, 5, 28);
        Meetup meetup = new Meetup(5, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Tuesday in another month with four Tuesdays")
    public void lastTuesdayInAnotherMonthWithFourTuesdays() {
        LocalDate expected = LocalDate.of(2013, 6, 25);
        Meetup meetup = new Meetup(6, 2013);
        assertThat(meetup.day(DayOfWeek.TUESDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Wednesday in a month with five Wednesdays")
    public void lastWednesdayInAMonthWithFiveWednesdays() {
        LocalDate expected = LocalDate.of(2013, 7, 31);
        Meetup meetup = new Meetup(7, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Wednesday in a month with four Wednesdays")
    public void lastWednesdayInAMonthWithFourWednesdays() {
        LocalDate expected = LocalDate.of(2013, 8, 28);
        Meetup meetup = new Meetup(8, 2013);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Thursday in a month with four Thursdays")
    public void lastThursdayInAMonthWithFourThursdays() {
        LocalDate expected = LocalDate.of(2013, 9, 26);
        Meetup meetup = new Meetup(9, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Thursday in a month with five Thursdays")
    public void lastThursdayInAMonthWithFiveThursdays() {
        LocalDate expected = LocalDate.of(2013, 10, 31);
        Meetup meetup = new Meetup(10, 2013);
        assertThat(meetup.day(DayOfWeek.THURSDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Friday in a month with five Fridays")
    public void lastFridayInAMonthWithFiveFridays() {
        LocalDate expected = LocalDate.of(2013, 11, 29);
        Meetup meetup = new Meetup(11, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Friday in a month with four Fridays")
    public void lastFridayInAMonthWithFourFridays() {
        LocalDate expected = LocalDate.of(2013, 12, 27);
        Meetup meetup = new Meetup(12, 2013);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Saturday in a month with four Saturdays")
    public void lastSaturdayInAMonthWithFourSaturdays() {
        LocalDate expected = LocalDate.of(2013, 1, 26);
        Meetup meetup = new Meetup(1, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Saturday in another month with four Saturdays")
    public void lastSaturdayInAnotherMonthWithFourSaturdays() {
        LocalDate expected = LocalDate.of(2013, 2, 23);
        Meetup meetup = new Meetup(2, 2013);
        assertThat(meetup.day(DayOfWeek.SATURDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Sunday in a month with five Sundays")
    public void lastSundayInAMonthWithFiveSundays() {
        LocalDate expected = LocalDate.of(2013, 3, 31);
        Meetup meetup = new Meetup(3, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Sunday in a month with four Sundays")
    public void lastSundayInAMonthWithFourSundays() {
        LocalDate expected = LocalDate.of(2013, 4, 28);
        Meetup meetup = new Meetup(4, 2013);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when last Wednesday in February in a leap year is the 29th")
    public void whenLastWednesdayInFebruaryInALeapYearIsThe29th() {
        LocalDate expected = LocalDate.of(2012, 2, 29);
        Meetup meetup = new Meetup(2, 2012);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("last Wednesday in December that is also the last day of the year")
    public void lastWednesdayInDecemberThatIsAlsoTheLastDayOfTheYear() {
        LocalDate expected = LocalDate.of(2014, 12, 31);
        Meetup meetup = new Meetup(12, 2014);
        assertThat(meetup.day(DayOfWeek.WEDNESDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when last Sunday in February in a non-leap year is not the 29th")
    public void whenLastSundayInFebruaryInANonLeapYearIsNotThe29th() {
        LocalDate expected = LocalDate.of(2015, 2, 22);
        Meetup meetup = new Meetup(2, 2015);
        assertThat(meetup.day(DayOfWeek.SUNDAY, MeetupSchedule.LAST))
                .isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("when first Friday is the 7th, the last day of the first week")
    public void whenFirstFridayIsThe7thTheLastDayOfTheFirstWeek() {
        LocalDate expected = LocalDate.of(2012, 12, 7);
        Meetup meetup = new Meetup(12, 2012);
        assertThat(meetup.day(DayOfWeek.FRIDAY, MeetupSchedule.FIRST))
                .isEqualTo(expected);
    }

}
