import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.offset;

public class BafflingBirthdaysTest {

    private BafflingBirthdays birthdays;

    @BeforeEach
    public void setUp() {
        birthdays = new BafflingBirthdays();
    }

    @Test
    @DisplayName("shared birthday -> one birthdate")
    public void sharedBirthdayOneBirthdate() {

        List<LocalDate> birthdates = List.of(LocalDate.parse("2000-01-01"));

        assertThat(birthdays.sharedBirthday(birthdates)).isFalse();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shared birthday -> two birthdates with same year, month, and day")
    public void sharedBirthdayTwoBirthdatesWithSameYearMonthAndDay() {

        List<LocalDate> birthdates = List.of(LocalDate.parse("2000-01-01"), LocalDate.parse("2000-01-01"));

        assertThat(birthdays.sharedBirthday(birthdates)).isTrue();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shared birthday -> two birthdates with same year and month, but different day")
    public void sharedBirthdayTwoBirthdatesWithSameYearAndMonthButDifferentDay() {

        List<LocalDate> birthdates = List.of(LocalDate.parse("2012-05-09"), LocalDate.parse("2012-05-17"));

        assertThat(birthdays.sharedBirthday(birthdates)).isFalse();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shared birthday -> two birthdates with same month and day, but different year")
    public void sharedBirthdayTwoBirthdatesWithSameMonthAndDayButDifferentYear() {

        List<LocalDate> birthdates = List.of(LocalDate.parse("1999-10-23"), LocalDate.parse("1988-10-23"));

        assertThat(birthdays.sharedBirthday(birthdates)).isTrue();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shared birthday -> two birthdates with same year, but different month and day")
    public void sharedBirthdayTwoBirthdatesWithSameYearButDifferentMonthAndDay() {

        List<LocalDate> birthdates = List.of(LocalDate.parse("2007-12-19"), LocalDate.parse("2007-04-27"));

        assertThat(birthdays.sharedBirthday(birthdates)).isFalse();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shared birthday -> two birthdates with different year, month, and day")
    public void sharedBirthdayTwoBirthdatesWithDifferentYearMonthAndDay() {

        List<LocalDate> birthdates = List.of(LocalDate.parse("1997-08-04"), LocalDate.parse("1963-11-23"));

        assertThat(birthdays.sharedBirthday(birthdates)).isFalse();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shared birthday -> multiple birthdates without shared birthday")
    public void sharedBirthdayMultipleBirthdatesWithoutSharedBirthday() {

        List<LocalDate> birthdates = List.of(
                        LocalDate.parse("1966-07-29"),
                        LocalDate.parse("1977-02-12"),
                        LocalDate.parse("2001-12-25"),
                        LocalDate.parse("1980-11-10")
                );

        assertThat(birthdays.sharedBirthday(birthdates)).isFalse();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shared birthday -> multiple birthdates with one shared birthday")
    public void sharedBirthdayMultipleBirthdatesWithOneSharedBirthday() {

        List<LocalDate> birthdates = List.of(
                        LocalDate.parse("1966-07-29"),
                        LocalDate.parse("1977-02-12"),
                        LocalDate.parse("2001-07-29"),
                        LocalDate.parse("1980-11-10")
                );

        assertThat(birthdays.sharedBirthday(birthdates)).isTrue();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shared birthday -> multiple birthdates with more than one shared birthday")
    public void sharedBirthdayMultipleBirthdatesWithMoreThanOneSharedBirthday() {

        List<LocalDate> birthdates = List.of(
                        LocalDate.parse("1966-07-29"),
                        LocalDate.parse("1977-02-12"),
                        LocalDate.parse("2001-12-25"),
                        LocalDate.parse("1980-07-29"),
                        LocalDate.parse("2019-02-12")
                );

        assertThat(birthdays.sharedBirthday(birthdates)).isTrue();

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("random birthdates -> generate requested number of birthdates")
    public void randomBirthdatesGenerateRequestedNumberOfBirthdates() {

        int groupSize = 50;
        assertThat(birthdays.randomBirthdates(groupSize).size()).isEqualTo(groupSize);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("random birthdates -> years are not leap years")
    public void randomBirthdatesYearsAreNotLeapYears() {

        assertThat(birthdays.randomBirthdates(100)).noneMatch(LocalDate::isLeapYear);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("random birthdates -> months are random")
    public void randomBirthdatesMonthsAreRandom() {

        assertThat(birthdays.randomBirthdates(500).stream().map(LocalDate::getMonth).distinct())
                .hasSizeGreaterThanOrEqualTo(7);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("random birthdates -> days are random")
    public void randomBirthdatesDaysAreRandom() {

        assertThat(birthdays.randomBirthdates(500).stream().map(LocalDate::getDayOfMonth).distinct())
                .hasSizeGreaterThanOrEqualTo(11);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("estimated probability of at least one shared birthday -> for one person")
    public void estimatedProbabilityOfAtLeastOneSharedBirthdayForOnePerson() {

        assertThat(birthdays.estimatedProbabilityOfSharedBirthday(1))
                .isEqualTo(0.0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("estimated probability of at least one shared birthday -> among ten people")
    public void estimatedProbabilityOfAtLeastOneSharedBirthdayAmongTenPeople() {

        assertThat(birthdays.estimatedProbabilityOfSharedBirthday(10))
                .isCloseTo(11.694818, offset(1.0));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("estimated probability of at least one shared birthday -> among twenty-three people")
    public void estimatedProbabilityOfAtLeastOneSharedBirthdayAmongTwentyThreePeo() {

        assertThat(birthdays.estimatedProbabilityOfSharedBirthday(23))
                .isCloseTo(50.729723, offset(1.0));

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("estimated probability of at least one shared birthday -> among seventy people")
    public void estimatedProbabilityOfAtLeastOneSharedBirthdayAmongSeventyPeople() {

        assertThat(birthdays.estimatedProbabilityOfSharedBirthday(70))
                .isCloseTo(99.915958, offset(1.0));

    }

}
