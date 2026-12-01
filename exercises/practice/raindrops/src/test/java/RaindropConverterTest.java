import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RaindropConverterTest {

    @Test
    @DisplayName("the sound for 1 is 1")
    public void theSoundFor1Is1() {
        assertThat(new RaindropConverter().convert(1))
                .isEqualTo("1");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 3 is Pling")
    public void theSoundFor3IsPling() {
        assertThat(new RaindropConverter().convert(3))
                .isEqualTo("Pling");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 5 is Plang")
    public void theSoundFor5IsPlang() {
        assertThat(new RaindropConverter().convert(5))
                .isEqualTo("Plang");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 7 is Plong")
    public void theSoundFor7IsPlong() {
        assertThat(new RaindropConverter().convert(7))
                .isEqualTo("Plong");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 6 is Pling as it has a factor 3")
    public void theSoundFor6IsPlingAsItHasAFactor3() {
        assertThat(new RaindropConverter().convert(6))
                .isEqualTo("Pling");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("2 to the power 3 does not make a raindrop sound as 3 is the exponent not the base")
    public void test2ToThePower3DoesNotMakeARaindropSoundAs3IsTheExponentNotTheBa() {
        assertThat(new RaindropConverter().convert(8))
                .isEqualTo("8");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 9 is Pling as it has a factor 3")
    public void theSoundFor9IsPlingAsItHasAFactor3() {
        assertThat(new RaindropConverter().convert(9))
                .isEqualTo("Pling");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 10 is Plang as it has a factor 5")
    public void theSoundFor10IsPlangAsItHasAFactor5() {
        assertThat(new RaindropConverter().convert(10))
                .isEqualTo("Plang");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 14 is Plong as it has a factor of 7")
    public void theSoundFor14IsPlongAsItHasAFactorOf7() {
        assertThat(new RaindropConverter().convert(14))
                .isEqualTo("Plong");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 15 is PlingPlang as it has factors 3 and 5")
    public void theSoundFor15IsPlingplangAsItHasFactors3And5() {
        assertThat(new RaindropConverter().convert(15))
                .isEqualTo("PlingPlang");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 21 is PlingPlong as it has factors 3 and 7")
    public void theSoundFor21IsPlingplongAsItHasFactors3And7() {
        assertThat(new RaindropConverter().convert(21))
                .isEqualTo("PlingPlong");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 25 is Plang as it has a factor 5")
    public void theSoundFor25IsPlangAsItHasAFactor5() {
        assertThat(new RaindropConverter().convert(25))
                .isEqualTo("Plang");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 27 is Pling as it has a factor 3")
    public void theSoundFor27IsPlingAsItHasAFactor3() {
        assertThat(new RaindropConverter().convert(27))
                .isEqualTo("Pling");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 35 is PlangPlong as it has factors 5 and 7")
    public void theSoundFor35IsPlangplongAsItHasFactors5And7() {
        assertThat(new RaindropConverter().convert(35))
                .isEqualTo("PlangPlong");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 49 is Plong as it has a factor 7")
    public void theSoundFor49IsPlongAsItHasAFactor7() {
        assertThat(new RaindropConverter().convert(49))
                .isEqualTo("Plong");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 52 is 52")
    public void theSoundFor52Is52() {
        assertThat(new RaindropConverter().convert(52))
                .isEqualTo("52");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 105 is PlingPlangPlong as it has factors 3, 5 and 7")
    public void theSoundFor105IsPlingplangplongAsItHasFactors35And7() {
        assertThat(new RaindropConverter().convert(105))
                .isEqualTo("PlingPlangPlong");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the sound for 3125 is Plang as it has a factor 5")
    public void theSoundFor3125IsPlangAsItHasAFactor5() {
        assertThat(new RaindropConverter().convert(3125))
                .isEqualTo("Plang");
    }

}
