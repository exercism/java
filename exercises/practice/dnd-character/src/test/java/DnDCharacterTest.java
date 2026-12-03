import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class DnDCharacterTest {

    private DnDCharacter dndCharacter;

    @BeforeEach
    public void setUp() {
        dndCharacter = new DnDCharacter();
    }

    @Test
    @DisplayName("ability modifier -> ability modifier for score 3 is -4")
    public void abilityModifierAbilityModifierForScore3Is4() {

        assertThat(dndCharacter.modifier(3))
                .isEqualTo(-4);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 4 is -3")
    public void abilityModifierAbilityModifierForScore4Is3() {

        assertThat(dndCharacter.modifier(4))
                .isEqualTo(-3);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 5 is -3")
    public void abilityModifierAbilityModifierForScore5Is3() {

        assertThat(dndCharacter.modifier(5))
                .isEqualTo(-3);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 6 is -2")
    public void abilityModifierAbilityModifierForScore6Is2() {

        assertThat(dndCharacter.modifier(6))
                .isEqualTo(-2);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 7 is -2")
    public void abilityModifierAbilityModifierForScore7Is2() {

        assertThat(dndCharacter.modifier(7))
                .isEqualTo(-2);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 8 is -1")
    public void abilityModifierAbilityModifierForScore8Is1() {

        assertThat(dndCharacter.modifier(8))
                .isEqualTo(-1);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 9 is -1")
    public void abilityModifierAbilityModifierForScore9Is1() {

        assertThat(dndCharacter.modifier(9))
                .isEqualTo(-1);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 10 is 0")
    public void abilityModifierAbilityModifierForScore10Is0() {

        assertThat(dndCharacter.modifier(10))
                .isEqualTo(0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 11 is 0")
    public void abilityModifierAbilityModifierForScore11Is0() {

        assertThat(dndCharacter.modifier(11))
                .isEqualTo(0);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 12 is +1")
    public void abilityModifierAbilityModifierForScore12Is1() {

        assertThat(dndCharacter.modifier(12))
                .isEqualTo(1);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 13 is +1")
    public void abilityModifierAbilityModifierForScore13Is1() {

        assertThat(dndCharacter.modifier(13))
                .isEqualTo(1);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 14 is +2")
    public void abilityModifierAbilityModifierForScore14Is2() {

        assertThat(dndCharacter.modifier(14))
                .isEqualTo(2);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 15 is +2")
    public void abilityModifierAbilityModifierForScore15Is2() {

        assertThat(dndCharacter.modifier(15))
                .isEqualTo(2);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 16 is +3")
    public void abilityModifierAbilityModifierForScore16Is3() {

        assertThat(dndCharacter.modifier(16))
                .isEqualTo(3);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 17 is +3")
    public void abilityModifierAbilityModifierForScore17Is3() {

        assertThat(dndCharacter.modifier(17))
                .isEqualTo(3);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("ability modifier -> ability modifier for score 18 is +4")
    public void abilityModifierAbilityModifierForScore18Is4() {

        assertThat(dndCharacter.modifier(18))
                .isEqualTo(4);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("random ability is within range")
    public void randomAbilityIsWithinRange() {

        for (int i = 0; i < 1000; i++) {
            int score = dndCharacter.ability(dndCharacter.rollDice());
            assertThat(score).isGreaterThan(2).isLessThan(19);
        }

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("random character is valid")
    public void randomCharacterIsValid() {

        for (int i = 0; i < 1000; i++) {
            DnDCharacter character = new DnDCharacter();
            assertThat(character.getStrength()).isGreaterThan(2).isLessThan(19);
            assertThat(character.getDexterity()).isGreaterThan(2).isLessThan(19);
            assertThat(character.getConstitution()).isGreaterThan(2).isLessThan(19);
            assertThat(character.getIntelligence()).isGreaterThan(2).isLessThan(19);
            assertThat(character.getWisdom()).isGreaterThan(2).isLessThan(19);
            assertThat(character.getCharisma()).isGreaterThan(2).isLessThan(19);
            assertThat(character.getHitpoints()).isEqualTo(10 + character.modifier(character.getConstitution()));
        }

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("each ability is only calculated once")
    public void eachAbilityIsOnlyCalculatedOnce() {

        DnDCharacter character = new DnDCharacter();
        assertThat(character.getStrength()).isEqualTo(character.getStrength());
        assertThat(character.getDexterity()).isEqualTo(character.getDexterity());
        assertThat(character.getConstitution()).isEqualTo(character.getConstitution());
        assertThat(character.getIntelligence()).isEqualTo(character.getIntelligence());
        assertThat(character.getWisdom()).isEqualTo(character.getWisdom());
        assertThat(character.getCharisma()).isEqualTo(character.getCharisma());

    }

}
