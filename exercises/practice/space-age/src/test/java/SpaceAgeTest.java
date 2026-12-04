import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.offset;

public class SpaceAgeTest {

    private static final double MAXIMUM_DELTA = 1E-02;

    @Test
    @DisplayName("age on Earth")
    public void ageOnEarth() {
        assertThat(new SpaceAge(1000000000L).onEarth())
                .isEqualTo(31.69, offset(MAXIMUM_DELTA));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("age on Mercury")
    public void ageOnMercury() {
        assertThat(new SpaceAge(2134835688L).onMercury())
                .isEqualTo(280.88, offset(MAXIMUM_DELTA));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("age on Venus")
    public void ageOnVenus() {
        assertThat(new SpaceAge(189839836L).onVenus())
                .isEqualTo(9.78, offset(MAXIMUM_DELTA));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("age on Mars")
    public void ageOnMars() {
        assertThat(new SpaceAge(2129871239L).onMars())
                .isEqualTo(35.88, offset(MAXIMUM_DELTA));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("age on Jupiter")
    public void ageOnJupiter() {
        assertThat(new SpaceAge(901876382L).onJupiter())
                .isEqualTo(2.41, offset(MAXIMUM_DELTA));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("age on Saturn")
    public void ageOnSaturn() {
        assertThat(new SpaceAge(2000000000L).onSaturn())
                .isEqualTo(2.15, offset(MAXIMUM_DELTA));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("age on Uranus")
    public void ageOnUranus() {
        assertThat(new SpaceAge(1210123456L).onUranus())
                .isEqualTo(0.46, offset(MAXIMUM_DELTA));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("age on Neptune")
    public void ageOnNeptune() {
        assertThat(new SpaceAge(1821023456L).onNeptune())
                .isEqualTo(0.35, offset(MAXIMUM_DELTA));
    }

}
