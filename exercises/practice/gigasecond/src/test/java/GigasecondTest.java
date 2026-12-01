import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

public class GigasecondTest {

    @Test
    @DisplayName("date only specification of time")
    public void dateOnlySpecificationOfTime() {
        assertThat(new Gigasecond(LocalDate.parse("2011-04-25")).getDateTime())
                .isEqualTo(LocalDateTime.parse("2043-01-01T01:46:40"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("second test for date only specification of time")
    public void secondTestForDateOnlySpecificationOfTime() {
        assertThat(new Gigasecond(LocalDate.parse("1977-06-13")).getDateTime())
                .isEqualTo(LocalDateTime.parse("2009-02-19T01:46:40"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("third test for date only specification of time")
    public void thirdTestForDateOnlySpecificationOfTime() {
        assertThat(new Gigasecond(LocalDate.parse("1959-07-19")).getDateTime())
                .isEqualTo(LocalDateTime.parse("1991-03-27T01:46:40"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full time specified")
    public void fullTimeSpecified() {
        assertThat(new Gigasecond(LocalDateTime.parse("2015-01-24T22:00:00")).getDateTime())
                .isEqualTo(LocalDateTime.parse("2046-10-02T23:46:40"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full time with day roll-over")
    public void fullTimeWithDayRollOver() {
        assertThat(new Gigasecond(LocalDateTime.parse("2015-01-24T23:59:59")).getDateTime())
                .isEqualTo(LocalDateTime.parse("2046-10-03T01:46:39"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("does not mutate the input")
    public void doesNotMutateTheInput() {
        LocalDateTime input = LocalDateTime.parse("2015-01-24T23:59:59");
        new Gigasecond(input).getDateTime();

        assertThat(input).isEqualTo(LocalDateTime.parse("2015-01-24T23:59:59"));
    }

}
