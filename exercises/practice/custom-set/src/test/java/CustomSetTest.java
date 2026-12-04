import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class CustomSetTest {

    @Test
    @DisplayName("Returns true if the set contains no elements -> sets with no elements are empty")
    public void returnsTrueIfTheSetContainsNoElementsSetsWithNoElementsAreEmpty() {
        CustomSet<Integer> customSet = new CustomSet<>(List.of());
        assertThat(customSet.isEmpty()).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Returns true if the set contains no elements -> sets with elements are not empty")
    public void returnsTrueIfTheSetContainsNoElementsSetsWithElementsAreNotEmpty() {
        CustomSet<Integer> customSet = new CustomSet<>(List.of(1));
        assertThat(customSet.isEmpty()).isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets can report if they contain an element -> nothing is contained in an empty set")
    public void setsCanReportIfTheyContainAnElementNothingIsContainedInAnEmptySet() {
        CustomSet<Integer> customSet = new CustomSet<>(List.of());
        assertThat(customSet.contains(1)).isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets can report if they contain an element -> when the element is in the set")
    public void setsCanReportIfTheyContainAnElementWhenTheElementIsInTheSet() {
        CustomSet<Integer> customSet = new CustomSet<>(List.of(1, 2, 3));
        assertThat(customSet.contains(1)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets can report if they contain an element -> when the element is not in the set")
    public void setsCanReportIfTheyContainAnElementWhenTheElementIsNotInTheSet() {
        CustomSet<Integer> customSet = new CustomSet<>(List.of(1, 2, 3));
        assertThat(customSet.contains(4)).isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("A set is a subset if all of its elements are contained in the other "
            + "set -> empty set is a subset of another empty set")
    public void aSetIsASubsetIfAllOfItsElementsAreContainedInTheOtherSetEmptySetI() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        assertThat(customSet2.isSubset(customSet1)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("A set is a subset if all of its elements are contained in the other "
            + "set -> empty set is a subset of non-empty set")
    public void aSetIsASubsetIfAllOfItsElementsAreContainedInTheOtherSetEmptySetI2() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(1));
        assertThat(customSet2.isSubset(customSet1)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("A set is a subset if all of its elements are contained in the other "
            + "set -> non-empty set is not a subset of empty set")
    public void aSetIsASubsetIfAllOfItsElementsAreContainedInTheOtherSetNonEmptyS() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        assertThat(customSet2.isSubset(customSet1)).isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("A set is a subset if all of its elements are contained in the other "
            + "set -> set is a subset of set with exact same elements")
    public void aSetIsASubsetIfAllOfItsElementsAreContainedInTheOtherSetSetIsASub() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2, 3));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(1, 2, 3));
        assertThat(customSet2.isSubset(customSet1)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("A set is a subset if all of its elements are contained in the other "
            + "set -> set is a subset of larger set with same elements")
    public void aSetIsASubsetIfAllOfItsElementsAreContainedInTheOtherSetSetIsASub2() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2, 3));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(4, 1, 2, 3));
        assertThat(customSet2.isSubset(customSet1)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("A set is a subset if all of its elements are contained in the other "
            + "set -> set is not a subset of set that does not contain its elements")
    public void aSetIsASubsetIfAllOfItsElementsAreContainedInTheOtherSetSetIsNotA() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2, 3));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(4, 1, 3));
        assertThat(customSet2.isSubset(customSet1)).isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets are disjoint if they share no elements -> the empty set is disjoint with itself")
    public void setsAreDisjointIfTheyShareNoElementsTheEmptySetIsDisjointWithItse() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        assertThat(customSet1.isDisjoint(customSet2)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets are disjoint if they share no elements -> empty set is disjoint "
            + "with non-empty set")
    public void setsAreDisjointIfTheyShareNoElementsEmptySetIsDisjointWithNonEmpt() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(1));
        assertThat(customSet1.isDisjoint(customSet2)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets are disjoint if they share no elements -> non-empty set is "
            + "disjoint with empty set")
    public void setsAreDisjointIfTheyShareNoElementsNonEmptySetIsDisjointWithEmpt() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        assertThat(customSet1.isDisjoint(customSet2)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets are disjoint if they share no elements -> sets are not disjoint "
            + "if they share an element")
    public void setsAreDisjointIfTheyShareNoElementsSetsAreNotDisjointIfTheyShare() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(2, 3));
        assertThat(customSet1.isDisjoint(customSet2)).isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets are disjoint if they share no elements -> sets are disjoint if "
            + "they share no elements")
    public void setsAreDisjointIfTheyShareNoElementsSetsAreDisjointIfTheyShareNoE() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(3, 4));
        assertThat(customSet1.isDisjoint(customSet2)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets with the same elements are equal -> empty sets are equal")
    public void setsWithTheSameElementsAreEqualEmptySetsAreEqual() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        assertThat(customSet1.equals(customSet2)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets with the same elements are equal -> empty set is not equal to non-empty set")
    public void setsWithTheSameElementsAreEqualEmptySetIsNotEqualToNonEmptySet() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(1, 2, 3));
        assertThat(customSet1.equals(customSet2)).isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets with the same elements are equal -> non-empty set is not equal to empty set")
    public void setsWithTheSameElementsAreEqualNonEmptySetIsNotEqualToEmptySet() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2, 3));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        assertThat(customSet1.equals(customSet2)).isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets with the same elements are equal -> sets with the same elements are equal")
    public void setsWithTheSameElementsAreEqualSetsWithTheSameElementsAreEqual() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(2, 1));
        assertThat(customSet1.equals(customSet2)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets with the same elements are equal -> sets with different elements are not equal")
    public void setsWithTheSameElementsAreEqualSetsWithDifferentElementsAreNotEqu() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2, 3));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(1, 2, 4));
        assertThat(customSet1.equals(customSet2)).isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets with the same elements are equal -> set is not equal to larger "
            + "set with same elements")
    public void setsWithTheSameElementsAreEqualSetIsNotEqualToLargerSetWithSameEl() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2, 3));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(1, 2, 3, 4));
        assertThat(customSet1.equals(customSet2)).isFalse();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sets with the same elements are equal -> set is equal to a set "
            + "constructed from an array with duplicates")
    public void setsWithTheSameElementsAreEqualSetIsEqualToASetConstructedFromAnA() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(1, 1));
        assertThat(customSet1.equals(customSet2)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Unique elements can be added to a set -> add to empty set")
    public void uniqueElementsCanBeAddedToASetAddToEmptySet() {
        CustomSet<Integer> customSet = new CustomSet<>(List.of());
        customSet.add(3);
        CustomSet<Integer> expected = new CustomSet<>(List.of(3));
        assertThat(customSet.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Unique elements can be added to a set -> add to non-empty set")
    public void uniqueElementsCanBeAddedToASetAddToNonEmptySet() {
        CustomSet<Integer> customSet = new CustomSet<>(List.of(1, 2, 4));
        customSet.add(3);
        CustomSet<Integer> expected = new CustomSet<>(List.of(1, 2, 3, 4));
        assertThat(customSet.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Unique elements can be added to a set -> adding an existing element "
            + "does not change the set")
    public void uniqueElementsCanBeAddedToASetAddingAnExistingElementDoesNotChang() {
        CustomSet<Integer> customSet = new CustomSet<>(List.of(1, 2, 3));
        customSet.add(3);
        CustomSet<Integer> expected = new CustomSet<>(List.of(1, 2, 3));
        assertThat(customSet.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Intersection returns a set of all shared elements -> intersection of "
            + "two empty sets is an empty set")
    public void intersectionReturnsASetOfAllSharedElementsIntersectionOfTwoEmptyS() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        CustomSet<Integer> actual = customSet1.getIntersection(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of());
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Intersection returns a set of all shared elements -> intersection of "
            + "an empty set and non-empty set is an empty set")
    public void intersectionReturnsASetOfAllSharedElementsIntersectionOfAnEmptySe() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(3, 2, 5));
        CustomSet<Integer> actual = customSet1.getIntersection(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of());
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Intersection returns a set of all shared elements -> intersection of a "
            + "non-empty set and an empty set is an empty set")
    public void intersectionReturnsASetOfAllSharedElementsIntersectionOfANonEmpty() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2, 3, 4));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        CustomSet<Integer> actual = customSet1.getIntersection(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of());
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Intersection returns a set of all shared elements -> intersection of "
            + "two sets with no shared elements is an empty set")
    public void intersectionReturnsASetOfAllSharedElementsIntersectionOfTwoSetsWi() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2, 3));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(4, 5, 6));
        CustomSet<Integer> actual = customSet1.getIntersection(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of());
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Intersection returns a set of all shared elements -> intersection of "
            + "two sets with shared elements is a set of the shared elements")
    public void intersectionReturnsASetOfAllSharedElementsIntersectionOfTwoSetsWi2() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2, 3, 4));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(3, 2, 5));
        CustomSet<Integer> actual = customSet1.getIntersection(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of(2, 3));
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Difference (or Complement) of a set is a set of all elements that are "
            + "only in the first set -> difference of two empty sets is an empty set")
    public void differenceOrComplementOfASetIsASetOfAllElementsThatAreOnlyInTheFi() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        CustomSet<Integer> actual = customSet1.getDifference(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of());
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Difference (or Complement) of a set is a set of all elements that are "
            + "only in the first set -> difference of empty set and non-empty set is "
            + "an empty set")
    public void differenceOrComplementOfASetIsASetOfAllElementsThatAreOnlyInTheFi2() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(3, 2, 5));
        CustomSet<Integer> actual = customSet1.getDifference(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of());
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Difference (or Complement) of a set is a set of all elements that are "
            + "only in the first set -> difference of a non-empty set and an empty "
            + "set is the non-empty set")
    public void differenceOrComplementOfASetIsASetOfAllElementsThatAreOnlyInTheFi3() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 2, 3, 4));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        CustomSet<Integer> actual = customSet1.getDifference(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of(1, 2, 3, 4));
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Difference (or Complement) of a set is a set of all elements that are "
            + "only in the first set -> difference of two non-empty sets is a set of "
            + "elements that are only in the first set")
    public void differenceOrComplementOfASetIsASetOfAllElementsThatAreOnlyInTheFi4() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(3, 2, 1));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(2, 4));
        CustomSet<Integer> actual = customSet1.getDifference(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of(1, 3));
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Difference (or Complement) of a set is a set of all elements that are "
            + "only in the first set -> difference removes all duplicates in the "
            + "first set")
    public void differenceOrComplementOfASetIsASetOfAllElementsThatAreOnlyInTheFi5() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 1));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(1));
        CustomSet<Integer> actual = customSet1.getDifference(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of());
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Union returns a set of all elements in either set -> union of empty "
            + "sets is an empty set")
    public void unionReturnsASetOfAllElementsInEitherSetUnionOfEmptySetsIsAnEmpty() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        CustomSet<Integer> actual = customSet1.getUnion(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of());
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Union returns a set of all elements in either set -> union of an empty "
            + "set and non-empty set is the non-empty set")
    public void unionReturnsASetOfAllElementsInEitherSetUnionOfAnEmptySetAndNonEm() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of());
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(2));
        CustomSet<Integer> actual = customSet1.getUnion(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of(2));
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Union returns a set of all elements in either set -> union of a "
            + "non-empty set and empty set is the non-empty set")
    public void unionReturnsASetOfAllElementsInEitherSetUnionOfANonEmptySetAndEmp() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 3));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of());
        CustomSet<Integer> actual = customSet1.getUnion(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of(1, 3));
        assertThat(actual.equals(expected)).isTrue();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Union returns a set of all elements in either set -> union of "
            + "non-empty sets contains all unique elements")
    public void unionReturnsASetOfAllElementsInEitherSetUnionOfNonEmptySetsContai() {
        CustomSet<Integer> customSet1 = new CustomSet<>(List.of(1, 3));
        CustomSet<Integer> customSet2 = new CustomSet<>(List.of(2, 3));
        CustomSet<Integer> actual = customSet1.getUnion(customSet2);
        CustomSet<Integer> expected = new CustomSet<>(List.of(3, 2, 1));
        assertThat(actual.equals(expected)).isTrue();
    }

}
