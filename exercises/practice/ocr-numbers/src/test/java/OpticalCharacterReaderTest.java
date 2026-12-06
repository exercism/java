import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class OpticalCharacterReaderTest {

    @Test
    @DisplayName("Recognizes 0")
    public void recognizes0() {
        assertThat(new OpticalCharacterReader().parse(List.of(" _ ", "| |", "|_|", "   ")))
                .isEqualTo("0");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes 1")
    public void recognizes1() {
        assertThat(new OpticalCharacterReader().parse(List.of("   ", "  |", "  |", "   ")))
                .isEqualTo("1");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Unreadable but correctly sized inputs return ?")
    public void unreadableButCorrectlySizedInputsReturn() {
        assertThat(new OpticalCharacterReader().parse(List.of("   ", "  _", "  |", "   ")))
                .isEqualTo("?");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Input with a number of lines that is not a multiple of four raises an error")
    public void inputWithANumberOfLinesThatIsNotAMultipleOfFourRaisesAnError() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new OpticalCharacterReader().parse(List.of(" _ ", "| |", "   ")))
                .withMessage("Number of input rows must be a positive multiple of 4");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Input with a number of columns that is not a multiple of three raises an error")
    public void inputWithANumberOfColumnsThatIsNotAMultipleOfThreeRaisesAnError() {
        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> new OpticalCharacterReader().parse(List.of("    ", "   |", "   |", "    ")))
                .withMessage("Number of input columns must be a positive multiple of 3");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes 110101100")
    public void recognizes110101100() {
        assertThat(new OpticalCharacterReader().parse(List.of(
                "       _     _        _  _ ",
                "  |  || |  || |  |  || || |",
                "  |  ||_|  ||_|  |  ||_||_|",
                "                           ")))
                .isEqualTo("110101100");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Garbled numbers in a string are replaced with ?")
    public void garbledNumbersInAStringAreReplacedWith() {
        assertThat(new OpticalCharacterReader().parse(List.of(
                "       _     _           _ ",
                "  |  || |  || |     || || |",
                "  |  | _|  ||_|  |  ||_||_|",
                "                           ")))
                .isEqualTo("11?10?1?0");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes 2")
    public void recognizes2() {
        assertThat(new OpticalCharacterReader().parse(List.of(" _ ", " _|", "|_ ", "   ")))
                .isEqualTo("2");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes 3")
    public void recognizes3() {
        assertThat(new OpticalCharacterReader().parse(List.of(" _ ", " _|", " _|", "   ")))
                .isEqualTo("3");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes 4")
    public void recognizes4() {
        assertThat(new OpticalCharacterReader().parse(List.of("   ", "|_|", "  |", "   ")))
                .isEqualTo("4");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes 5")
    public void recognizes5() {
        assertThat(new OpticalCharacterReader().parse(List.of(" _ ", "|_ ", " _|", "   ")))
                .isEqualTo("5");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes 6")
    public void recognizes6() {
        assertThat(new OpticalCharacterReader().parse(List.of(" _ ", "|_ ", "|_|", "   ")))
                .isEqualTo("6");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes 7")
    public void recognizes7() {
        assertThat(new OpticalCharacterReader().parse(List.of(" _ ", "  |", "  |", "   ")))
                .isEqualTo("7");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes 8")
    public void recognizes8() {
        assertThat(new OpticalCharacterReader().parse(List.of(" _ ", "|_|", "|_|", "   ")))
                .isEqualTo("8");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes 9")
    public void recognizes9() {
        assertThat(new OpticalCharacterReader().parse(List.of(" _ ", "|_|", " _|", "   ")))
                .isEqualTo("9");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Recognizes string of decimal numbers")
    public void recognizesStringOfDecimalNumbers() {
        assertThat(new OpticalCharacterReader().parse(List.of(
                "    _  _     _  _  _  _  _  _ ",
                "  | _| _||_||_ |_   ||_||_|| |",
                "  ||_  _|  | _||_|  ||_| _||_|",
                "                              ")))
                .isEqualTo("1234567890");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Numbers separated by empty lines are recognized. Lines are joined by commas.")
    public void numbersSeparatedByEmptyLinesAreRecognizedLinesAreJoinedByCommas() {
        assertThat(new OpticalCharacterReader().parse(List.of(
                "    _  _ ",
                "  | _| _|",
                "  ||_  _|",
                "         ",
                "    _  _ ",
                "|_||_ |_ ",
                "  | _||_|",
                "         ",
                " _  _  _ ",
                "  ||_||_|",
                "  ||_| _|",
                "         ")))
                .isEqualTo("123,456,789");
    }

}
