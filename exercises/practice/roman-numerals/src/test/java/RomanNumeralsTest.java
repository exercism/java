import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RomanNumeralsTest {

    @Test
    @DisplayName("1 is I")
    public void test1IsI() {
        assertThat(new RomanNumerals(1).getRomanNumeral())
                .isEqualTo("I");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("2 is II")
    public void test2IsIi() {
        assertThat(new RomanNumerals(2).getRomanNumeral())
                .isEqualTo("II");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("3 is III")
    public void test3IsIii() {
        assertThat(new RomanNumerals(3).getRomanNumeral())
                .isEqualTo("III");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("4 is IV")
    public void test4IsIv() {
        assertThat(new RomanNumerals(4).getRomanNumeral())
                .isEqualTo("IV");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("5 is V")
    public void test5IsV() {
        assertThat(new RomanNumerals(5).getRomanNumeral())
                .isEqualTo("V");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("6 is VI")
    public void test6IsVi() {
        assertThat(new RomanNumerals(6).getRomanNumeral())
                .isEqualTo("VI");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("9 is IX")
    public void test9IsIx() {
        assertThat(new RomanNumerals(9).getRomanNumeral())
                .isEqualTo("IX");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("16 is XVI")
    public void test16IsXvi() {
        assertThat(new RomanNumerals(16).getRomanNumeral())
                .isEqualTo("XVI");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("27 is XXVII")
    public void test27IsXxvii() {
        assertThat(new RomanNumerals(27).getRomanNumeral())
                .isEqualTo("XXVII");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("48 is XLVIII")
    public void test48IsXlviii() {
        assertThat(new RomanNumerals(48).getRomanNumeral())
                .isEqualTo("XLVIII");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("49 is XLIX")
    public void test49IsXlix() {
        assertThat(new RomanNumerals(49).getRomanNumeral())
                .isEqualTo("XLIX");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("59 is LIX")
    public void test59IsLix() {
        assertThat(new RomanNumerals(59).getRomanNumeral())
                .isEqualTo("LIX");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("66 is LXVI")
    public void test66IsLxvi() {
        assertThat(new RomanNumerals(66).getRomanNumeral())
                .isEqualTo("LXVI");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("93 is XCIII")
    public void test93IsXciii() {
        assertThat(new RomanNumerals(93).getRomanNumeral())
                .isEqualTo("XCIII");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("141 is CXLI")
    public void test141IsCxli() {
        assertThat(new RomanNumerals(141).getRomanNumeral())
                .isEqualTo("CXLI");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("163 is CLXIII")
    public void test163IsClxiii() {
        assertThat(new RomanNumerals(163).getRomanNumeral())
                .isEqualTo("CLXIII");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("166 is CLXVI")
    public void test166IsClxvi() {
        assertThat(new RomanNumerals(166).getRomanNumeral())
                .isEqualTo("CLXVI");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("402 is CDII")
    public void test402IsCdii() {
        assertThat(new RomanNumerals(402).getRomanNumeral())
                .isEqualTo("CDII");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("575 is DLXXV")
    public void test575IsDlxxv() {
        assertThat(new RomanNumerals(575).getRomanNumeral())
                .isEqualTo("DLXXV");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("666 is DCLXVI")
    public void test666IsDclxvi() {
        assertThat(new RomanNumerals(666).getRomanNumeral())
                .isEqualTo("DCLXVI");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("911 is CMXI")
    public void test911IsCmxi() {
        assertThat(new RomanNumerals(911).getRomanNumeral())
                .isEqualTo("CMXI");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("1024 is MXXIV")
    public void test1024IsMxxiv() {
        assertThat(new RomanNumerals(1024).getRomanNumeral())
                .isEqualTo("MXXIV");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("1666 is MDCLXVI")
    public void test1666IsMdclxvi() {
        assertThat(new RomanNumerals(1666).getRomanNumeral())
                .isEqualTo("MDCLXVI");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("3000 is MMM")
    public void test3000IsMmm() {
        assertThat(new RomanNumerals(3000).getRomanNumeral())
                .isEqualTo("MMM");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("3001 is MMMI")
    public void test3001IsMmmi() {
        assertThat(new RomanNumerals(3001).getRomanNumeral())
                .isEqualTo("MMMI");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("3888 is MMMDCCCLXXXVIII")
    public void test3888IsMmmdccclxxxviii() {
        assertThat(new RomanNumerals(3888).getRomanNumeral())
                .isEqualTo("MMMDCCCLXXXVIII");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("3999 is MMMCMXCIX")
    public void test3999IsMmmcmxcix() {
        assertThat(new RomanNumerals(3999).getRomanNumeral())
                .isEqualTo("MMMCMXCIX");
    }

}
