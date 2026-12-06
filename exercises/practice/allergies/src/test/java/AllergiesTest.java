import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class AllergiesTest {

    @Test
    @DisplayName("testing for eggs allergy -> not allergic to anything")
    public void testingForEggsAllergyNotAllergicToAnything() {
        assertThat(new Allergies(0).isAllergicTo(Allergen.EGGS))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for eggs allergy -> allergic only to eggs")
    public void testingForEggsAllergyAllergicOnlyToEggs() {
        assertThat(new Allergies(1).isAllergicTo(Allergen.EGGS))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for eggs allergy -> allergic to eggs and something else")
    public void testingForEggsAllergyAllergicToEggsAndSomethingElse() {
        assertThat(new Allergies(3).isAllergicTo(Allergen.EGGS))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for eggs allergy -> allergic to something, but not eggs")
    public void testingForEggsAllergyAllergicToSomethingButNotEggs() {
        assertThat(new Allergies(2).isAllergicTo(Allergen.EGGS))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for eggs allergy -> allergic to everything")
    public void testingForEggsAllergyAllergicToEverything() {
        assertThat(new Allergies(255).isAllergicTo(Allergen.EGGS))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for peanuts allergy -> not allergic to anything")
    public void testingForPeanutsAllergyNotAllergicToAnything() {
        assertThat(new Allergies(0).isAllergicTo(Allergen.PEANUTS))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for peanuts allergy -> allergic only to peanuts")
    public void testingForPeanutsAllergyAllergicOnlyToPeanuts() {
        assertThat(new Allergies(2).isAllergicTo(Allergen.PEANUTS))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for peanuts allergy -> allergic to peanuts and something else")
    public void testingForPeanutsAllergyAllergicToPeanutsAndSomethingElse() {
        assertThat(new Allergies(7).isAllergicTo(Allergen.PEANUTS))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for peanuts allergy -> allergic to something, but not peanuts")
    public void testingForPeanutsAllergyAllergicToSomethingButNotPeanuts() {
        assertThat(new Allergies(5).isAllergicTo(Allergen.PEANUTS))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for peanuts allergy -> allergic to everything")
    public void testingForPeanutsAllergyAllergicToEverything() {
        assertThat(new Allergies(255).isAllergicTo(Allergen.PEANUTS))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for shellfish allergy -> not allergic to anything")
    public void testingForShellfishAllergyNotAllergicToAnything() {
        assertThat(new Allergies(0).isAllergicTo(Allergen.SHELLFISH))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for shellfish allergy -> allergic only to shellfish")
    public void testingForShellfishAllergyAllergicOnlyToShellfish() {
        assertThat(new Allergies(4).isAllergicTo(Allergen.SHELLFISH))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for shellfish allergy -> allergic to shellfish and something else")
    public void testingForShellfishAllergyAllergicToShellfishAndSomethingElse() {
        assertThat(new Allergies(14).isAllergicTo(Allergen.SHELLFISH))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for shellfish allergy -> allergic to something, but not shellfish")
    public void testingForShellfishAllergyAllergicToSomethingButNotShellfish() {
        assertThat(new Allergies(10).isAllergicTo(Allergen.SHELLFISH))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for shellfish allergy -> allergic to everything")
    public void testingForShellfishAllergyAllergicToEverything() {
        assertThat(new Allergies(255).isAllergicTo(Allergen.SHELLFISH))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for strawberries allergy -> not allergic to anything")
    public void testingForStrawberriesAllergyNotAllergicToAnything() {
        assertThat(new Allergies(0).isAllergicTo(Allergen.STRAWBERRIES))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for strawberries allergy -> allergic only to strawberries")
    public void testingForStrawberriesAllergyAllergicOnlyToStrawberries() {
        assertThat(new Allergies(8).isAllergicTo(Allergen.STRAWBERRIES))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for strawberries allergy -> allergic to strawberries and something else")
    public void testingForStrawberriesAllergyAllergicToStrawberriesAndSomethingEl() {
        assertThat(new Allergies(28).isAllergicTo(Allergen.STRAWBERRIES))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for strawberries allergy -> allergic to something, but not strawberries")
    public void testingForStrawberriesAllergyAllergicToSomethingButNotStrawberrie() {
        assertThat(new Allergies(20).isAllergicTo(Allergen.STRAWBERRIES))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for strawberries allergy -> allergic to everything")
    public void testingForStrawberriesAllergyAllergicToEverything() {
        assertThat(new Allergies(255).isAllergicTo(Allergen.STRAWBERRIES))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for tomatoes allergy -> not allergic to anything")
    public void testingForTomatoesAllergyNotAllergicToAnything() {
        assertThat(new Allergies(0).isAllergicTo(Allergen.TOMATOES))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for tomatoes allergy -> allergic only to tomatoes")
    public void testingForTomatoesAllergyAllergicOnlyToTomatoes() {
        assertThat(new Allergies(16).isAllergicTo(Allergen.TOMATOES))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for tomatoes allergy -> allergic to tomatoes and something else")
    public void testingForTomatoesAllergyAllergicToTomatoesAndSomethingElse() {
        assertThat(new Allergies(56).isAllergicTo(Allergen.TOMATOES))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for tomatoes allergy -> allergic to something, but not tomatoes")
    public void testingForTomatoesAllergyAllergicToSomethingButNotTomatoes() {
        assertThat(new Allergies(40).isAllergicTo(Allergen.TOMATOES))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for tomatoes allergy -> allergic to everything")
    public void testingForTomatoesAllergyAllergicToEverything() {
        assertThat(new Allergies(255).isAllergicTo(Allergen.TOMATOES))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for chocolate allergy -> not allergic to anything")
    public void testingForChocolateAllergyNotAllergicToAnything() {
        assertThat(new Allergies(0).isAllergicTo(Allergen.CHOCOLATE))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for chocolate allergy -> allergic only to chocolate")
    public void testingForChocolateAllergyAllergicOnlyToChocolate() {
        assertThat(new Allergies(32).isAllergicTo(Allergen.CHOCOLATE))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for chocolate allergy -> allergic to chocolate and something else")
    public void testingForChocolateAllergyAllergicToChocolateAndSomethingElse() {
        assertThat(new Allergies(112).isAllergicTo(Allergen.CHOCOLATE))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for chocolate allergy -> allergic to something, but not chocolate")
    public void testingForChocolateAllergyAllergicToSomethingButNotChocolate() {
        assertThat(new Allergies(80).isAllergicTo(Allergen.CHOCOLATE))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for chocolate allergy -> allergic to everything")
    public void testingForChocolateAllergyAllergicToEverything() {
        assertThat(new Allergies(255).isAllergicTo(Allergen.CHOCOLATE))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for pollen allergy -> not allergic to anything")
    public void testingForPollenAllergyNotAllergicToAnything() {
        assertThat(new Allergies(0).isAllergicTo(Allergen.POLLEN))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for pollen allergy -> allergic only to pollen")
    public void testingForPollenAllergyAllergicOnlyToPollen() {
        assertThat(new Allergies(64).isAllergicTo(Allergen.POLLEN))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for pollen allergy -> allergic to pollen and something else")
    public void testingForPollenAllergyAllergicToPollenAndSomethingElse() {
        assertThat(new Allergies(224).isAllergicTo(Allergen.POLLEN))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for pollen allergy -> allergic to something, but not pollen")
    public void testingForPollenAllergyAllergicToSomethingButNotPollen() {
        assertThat(new Allergies(160).isAllergicTo(Allergen.POLLEN))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for pollen allergy -> allergic to everything")
    public void testingForPollenAllergyAllergicToEverything() {
        assertThat(new Allergies(255).isAllergicTo(Allergen.POLLEN))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for cats allergy -> not allergic to anything")
    public void testingForCatsAllergyNotAllergicToAnything() {
        assertThat(new Allergies(0).isAllergicTo(Allergen.CATS))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for cats allergy -> allergic only to cats")
    public void testingForCatsAllergyAllergicOnlyToCats() {
        assertThat(new Allergies(128).isAllergicTo(Allergen.CATS))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for cats allergy -> allergic to cats and something else")
    public void testingForCatsAllergyAllergicToCatsAndSomethingElse() {
        assertThat(new Allergies(192).isAllergicTo(Allergen.CATS))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for cats allergy -> allergic to something, but not cats")
    public void testingForCatsAllergyAllergicToSomethingButNotCats() {
        assertThat(new Allergies(64).isAllergicTo(Allergen.CATS))
                .isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("testing for cats allergy -> allergic to everything")
    public void testingForCatsAllergyAllergicToEverything() {
        assertThat(new Allergies(255).isAllergicTo(Allergen.CATS))
                .isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list when: -> no allergies")
    public void listWhenNoAllergies() {
        assertThat(new Allergies(0).getList())
                .isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list when: -> just eggs")
    public void listWhenJustEggs() {
        assertThat(new Allergies(1).getList())
                .containsExactly(Allergen.EGGS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list when: -> just peanuts")
    public void listWhenJustPeanuts() {
        assertThat(new Allergies(2).getList())
                .containsExactly(Allergen.PEANUTS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list when: -> just strawberries")
    public void listWhenJustStrawberries() {
        assertThat(new Allergies(8).getList())
                .containsExactly(Allergen.STRAWBERRIES);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list when: -> eggs and peanuts")
    public void listWhenEggsAndPeanuts() {
        assertThat(new Allergies(3).getList())
                .containsExactly(Allergen.EGGS, Allergen.PEANUTS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list when: -> more than eggs but not peanuts")
    public void listWhenMoreThanEggsButNotPeanuts() {
        assertThat(new Allergies(5).getList())
                .containsExactly(Allergen.EGGS, Allergen.SHELLFISH);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list when: -> lots of stuff")
    public void listWhenLotsOfStuff() {
        assertThat(new Allergies(248).getList())
                .containsExactly(
                        Allergen.STRAWBERRIES,
                        Allergen.TOMATOES,
                        Allergen.CHOCOLATE,
                        Allergen.POLLEN,
                        Allergen.CATS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list when: -> everything")
    public void listWhenEverything() {
        assertThat(new Allergies(255).getList())
                .containsExactly(
                        Allergen.EGGS,
                        Allergen.PEANUTS,
                        Allergen.SHELLFISH,
                        Allergen.STRAWBERRIES,
                        Allergen.TOMATOES,
                        Allergen.CHOCOLATE,
                        Allergen.POLLEN,
                        Allergen.CATS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list when: -> no allergen score parts")
    public void listWhenNoAllergenScoreParts() {
        assertThat(new Allergies(509).getList())
                .containsExactly(
                        Allergen.EGGS,
                        Allergen.SHELLFISH,
                        Allergen.STRAWBERRIES,
                        Allergen.TOMATOES,
                        Allergen.CHOCOLATE,
                        Allergen.POLLEN,
                        Allergen.CATS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list when: -> no allergen score parts without highest valid score")
    public void listWhenNoAllergenScorePartsWithoutHighestValidScore() {
        assertThat(new Allergies(257).getList())
                .containsExactly(Allergen.EGGS);
    }

}
