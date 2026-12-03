import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(LocaleExtension.class)
public class LedgerTest {

    private Ledger ledger;

    @BeforeEach
    public void setUp() {
        ledger = new Ledger();
    }

    @Test
    @DisplayName("empty ledger")
    public void emptyLedger() {
        assertThat(ledger.format(
                "USD",
                "en-US",
                new Ledger.LedgerEntry[]{}))
                .isEqualTo("Date       | Description               | Change       ");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one entry")
    public void oneEntry() {
        assertThat(ledger.format(
                "USD",
                "en-US",
                new Ledger.LedgerEntry[]{
                        ledger.createLedgerEntry("2015-01-01", "Buy present", -1000)
                }))
                .isEqualTo("Date       | Description               | Change       \n"
                        + "01/01/2015 | Buy present               |      ($10.00)");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("credit and debit")
    public void creditAndDebit() {
        assertThat(ledger.format(
                "USD",
                "en-US",
                new Ledger.LedgerEntry[]{
                        ledger.createLedgerEntry("2015-01-02", "Get present", 1000),
                        ledger.createLedgerEntry("2015-01-01", "Buy present", -1000)
                }))
                .isEqualTo("Date       | Description               | Change       \n"
                        + "01/01/2015 | Buy present               |      ($10.00)\n"
                        + "01/02/2015 | Get present               |       $10.00 ");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("final order tie breaker is change")
    public void finalOrderTieBreakerIsChange() {
        assertThat(ledger.format(
                "USD",
                "en-US",
                new Ledger.LedgerEntry[]{
                        ledger.createLedgerEntry("2015-01-01", "Something", 0),
                        ledger.createLedgerEntry("2015-01-01", "Something", -1),
                        ledger.createLedgerEntry("2015-01-01", "Something", 1)
                }))
                .isEqualTo("Date       | Description               | Change       \n"
                        + "01/01/2015 | Something                 |       ($0.01)\n"
                        + "01/01/2015 | Something                 |        $0.00 \n"
                        + "01/01/2015 | Something                 |        $0.01 ");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("overlong description is truncated")
    public void overlongDescriptionIsTruncated() {
        assertThat(ledger.format(
                "USD",
                "en-US",
                new Ledger.LedgerEntry[]{
                        ledger.createLedgerEntry("2015-01-01", "Freude schoner Gotterfunken", -123456)
                }))
                .isEqualTo("Date       | Description               | Change       \n"
                        + "01/01/2015 | Freude schoner Gotterf... |   ($1,234.56)");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("euros")
    public void euros() {
        assertThat(ledger.format(
                "EUR",
                "en-US",
                new Ledger.LedgerEntry[]{
                        ledger.createLedgerEntry("2015-01-01", "Buy present", -1000)
                }))
                .isEqualTo("Date       | Description               | Change       \n"
                        + "01/01/2015 | Buy present               |      (€10.00)");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Dutch locale")
    public void dutchLocale() {
        assertThat(ledger.format(
                "USD",
                "nl-NL",
                new Ledger.LedgerEntry[]{
                        ledger.createLedgerEntry("2015-03-12", "Buy present", 123456)
                }))
                .isEqualTo("Datum      | Omschrijving              | Verandering  \n"
                        + "12/03/2015 | Buy present               |   $ 1.234,56 ");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Dutch locale and euros")
    public void dutchLocaleAndEuros() {
        assertThat(ledger.format(
                "EUR",
                "nl-NL",
                new Ledger.LedgerEntry[]{
                        ledger.createLedgerEntry("2015-03-12", "Buy present", 123456)
                }))
                .isEqualTo("Datum      | Omschrijving              | Verandering  \n"
                        + "12/03/2015 | Buy present               |   € 1.234,56 ");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Dutch negative number with 3 digits before decimal point")
    public void dutchNegativeNumberWith3DigitsBeforeDecimalPoint() {
        assertThat(ledger.format(
                "USD",
                "nl-NL",
                new Ledger.LedgerEntry[]{
                        ledger.createLedgerEntry("2015-03-12", "Buy present", -12345)
                }))
                .isEqualTo("Datum      | Omschrijving              | Verandering  \n"
                        + "12/03/2015 | Buy present               |    $ -123,45 ");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("American negative number with 3 digits before decimal point")
    public void americanNegativeNumberWith3DigitsBeforeDecimalPoint() {
        assertThat(ledger.format(
                "USD",
                "en-US",
                new Ledger.LedgerEntry[]{
                        ledger.createLedgerEntry("2015-03-12", "Buy present", -12345)
                }))
                .isEqualTo("Date       | Description               | Change       \n"
                        + "03/12/2015 | Buy present               |     ($123.45)");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple entries on same date ordered by description")
    public void multipleEntriesOnSameDateOrderedByDescription() {
        assertThat(ledger.format(
                "USD",
                "en-US",
                new Ledger.LedgerEntry[]{
                        ledger.createLedgerEntry("2015-01-01", "Get present", 1000),
                        ledger.createLedgerEntry("2015-01-01", "Buy present", -1000)
                }))
                .isEqualTo("Date       | Description               | Change       \n"
                        + "01/01/2015 | Buy present               |      ($10.00)\n"
                        + "01/01/2015 | Get present               |       $10.00 ");
    }

}
