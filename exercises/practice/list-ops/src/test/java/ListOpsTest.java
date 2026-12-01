import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class ListOpsTest {

    @Test
    @DisplayName("append entries to a list and return the new list -> empty lists")
    public void appendEntriesToAListAndReturnTheNewListEmptyLists() {
        assertThat(ListOps.append(List.of(), List.of())).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("append entries to a list and return the new list -> list to empty list")
    public void appendEntriesToAListAndReturnTheNewListListToEmptyList() {
        assertThat(ListOps.append(List.of(), List.of(1, 2, 3, 4)))
                .isEqualTo(List.of(1, 2, 3, 4));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("append entries to a list and return the new list -> empty list to list")
    public void appendEntriesToAListAndReturnTheNewListEmptyListToList() {
        assertThat(ListOps.append(List.of(1, 2, 3, 4), List.of()))
                .isEqualTo(List.of(1, 2, 3, 4));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("append entries to a list and return the new list -> non-empty lists")
    public void appendEntriesToAListAndReturnTheNewListNonEmptyLists() {
        assertThat(ListOps.append(List.of(1, 2), List.of(2, 3, 4, 5)))
                .isEqualTo(List.of(1, 2, 2, 3, 4, 5));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("concatenate a list of lists -> empty list")
    public void concatenateAListOfListsEmptyList() {
        assertThat(ListOps.concat(List.of())).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("concatenate a list of lists -> list of lists")
    public void concatenateAListOfListsListOfLists() {
        List<List<Character>> listOfLists = List.of(
                List.of('1', '2'),
                List.of('3'),
                List.of(),
                List.of('4', '5', '6')
        );
        assertThat(ListOps.concat(listOfLists)).containsExactly('1', '2', '3', '4', '5', '6');
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("concatenate a list of lists -> list of nested lists")
    public void concatenateAListOfListsListOfNestedLists() {
        List<List<List<Character>>> listOfNestedLists = List.of(
                List.of(
                        List.of('1'),
                        List.of('2')
                ),
                List.of(
                        List.of('3')
                ),
                List.of(
                        List.of()
                ),
                List.of(
                        List.of('4', '5', '6')
                )
        );
        assertThat(ListOps.concat(listOfNestedLists))
                .isEqualTo(List.of(
                        List.of('1'),
                        List.of('2'),
                        List.of('3'),
                        List.of(),
                        List.of('4', '5', '6')
                ));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("filter list returning only values that satisfy the filter function -> empty list")
    public void filterListReturningOnlyValuesThatSatisfyTheFilterFunctionEmptyLis() {
        assertThat(ListOps.filter(List.<Integer>of(), integer -> integer % 2 == 1))
                .isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("filter list returning only values that satisfy the filter function -> non-empty list")
    public void filterListReturningOnlyValuesThatSatisfyTheFilterFunctionNonEmpty() {
        assertThat(ListOps.filter(List.of(1, 2, 3, 5), integer -> integer % 2 == 1))
                .containsExactly(1, 3, 5);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the length of a list -> empty list")
    public void returnsTheLengthOfAListEmptyList() {
        assertThat(ListOps.size(List.of())).isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("returns the length of a list -> non-empty list")
    public void returnsTheLengthOfAListNonEmptyList() {
        assertThat(ListOps.size(List.of("one", "two", "three", "four"))).isEqualTo(4);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("return a list of elements whose values equal the list value "
            + "transformed by the mapping function -> empty list")
    public void returnAListOfElementsWhoseValuesEqualTheListValueTransformedByThe() {
        assertThat(ListOps.map(List.<Integer>of(), integer -> integer + 1)).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("return a list of elements whose values equal the list value "
            + "transformed by the mapping function -> non-empty list")
    public void returnAListOfElementsWhoseValuesEqualTheListValueTransformedByThe2() {
        assertThat(ListOps.map(List.of(1, 3, 5, 7), integer -> integer + 1))
                .containsExactly(2, 4, 6, 8);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("folds (reduces) the given list from the left with a function -> empty list")
    public void foldsReducesTheGivenListFromTheLeftWithAFunctionEmptyList() {
        assertThat(ListOps.foldLeft(List.<Double>of(), 2.0, (acc, el) -> el * acc))
                .isEqualTo(2.0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("folds (reduces) the given list from the left with a function -> "
            + "direction independent function applied to non-empty list")
    public void foldsReducesTheGivenListFromTheLeftWithAFunctionDirectionIndepend() {
        assertThat(ListOps.foldLeft(List.of(1, 2, 3, 4), 5, Integer::sum))
                .isEqualTo(15);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("folds (reduces) the given list from the left with a function -> "
            + "direction dependent function applied to non-empty list")
    public void foldsReducesTheGivenListFromTheLeftWithAFunctionDirectionDependen() {
        assertThat(ListOps.foldLeft(List.of(1.0, 2.0, 3.0, 4.0), 24.0, (acc, el) -> el / acc))
                .isEqualTo(64.0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("folds (reduces) the given list from the right with a function -> empty list")
    public void foldsReducesTheGivenListFromTheRightWithAFunctionEmptyList() {
        assertThat(ListOps.foldRight(List.<Double>of(), 2.0, (el, acc) -> el * acc))
                .isEqualTo(2.0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("folds (reduces) the given list from the right with a function -> "
            + "direction independent function applied to non-empty list")
    public void foldsReducesTheGivenListFromTheRightWithAFunctionDirectionIndepen() {
        assertThat(ListOps.foldRight(List.of(1, 2, 3, 4), 5, Integer::sum))
                .isEqualTo(15);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("folds (reduces) the given list from the right with a function -> "
            + "direction dependent function applied to non-empty list")
    public void foldsReducesTheGivenListFromTheRightWithAFunctionDirectionDepende() {
        assertThat(ListOps.foldRight(List.of(1.0, 2.0, 3.0, 4.0), 24.0, (el, acc) -> el / acc))
                .isEqualTo(9.0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reverse the elements of the list -> empty list")
    public void reverseTheElementsOfTheListEmptyList() {
        assertThat(ListOps.reverse(List.of())).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reverse the elements of the list -> non-empty list")
    public void reverseTheElementsOfTheListNonEmptyList() {
        assertThat(ListOps.reverse(List.of('1', '3', '5', '7')))
                .containsExactly('7', '5', '3', '1');
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reverse the elements of the list -> list of lists is not flattened")
    public void reverseTheElementsOfTheListListOfListsIsNotFlattened() {
        List<List<Character>> listOfLists = List.of(
                List.of('1', '2'),
                List.of('3'),
                List.of(),
                List.of('4', '5', '6')
        );
        assertThat(ListOps.reverse(listOfLists)).containsExactly(
                List.of('4', '5', '6'),
                List.of(),
                List.of('3'),
                List.of('1', '2')
        );
    }

}
