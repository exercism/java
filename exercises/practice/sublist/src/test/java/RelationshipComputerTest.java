import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class RelationshipComputerTest {

    @Test
    @DisplayName("empty lists")
    public void emptyLists() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(), List.of());
        assertThat(relationship).isEqualTo(Relationship.EQUAL);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("empty list within non empty list")
    public void emptyListWithinNonEmptyList() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(), List.of(1, 2, 3));
        assertThat(relationship).isEqualTo(Relationship.SUBLIST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("non empty list contains empty list")
    public void nonEmptyListContainsEmptyList() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(1, 2, 3), List.of());
        assertThat(relationship).isEqualTo(Relationship.SUPERLIST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("list equals itself")
    public void listEqualsItself() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(1, 2, 3), List.of(1, 2, 3));
        assertThat(relationship).isEqualTo(Relationship.EQUAL);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("different lists")
    public void differentLists() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(1, 2, 3), List.of(2, 3, 4));
        assertThat(relationship).isEqualTo(Relationship.UNEQUAL);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("false start")
    public void falseStart() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(1, 2, 5), List.of(0, 1, 2, 3, 1, 2, 5, 6));
        assertThat(relationship).isEqualTo(Relationship.SUBLIST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("consecutive")
    public void consecutive() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(1, 1, 2), List.of(0, 1, 1, 1, 2, 1, 2));
        assertThat(relationship).isEqualTo(Relationship.SUBLIST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("sublist at start")
    public void sublistAtStart() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(0, 1, 2), List.of(0, 1, 2, 3, 4, 5));
        assertThat(relationship).isEqualTo(Relationship.SUBLIST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("sublist in middle")
    public void sublistInMiddle() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(2, 3, 4), List.of(0, 1, 2, 3, 4, 5));
        assertThat(relationship).isEqualTo(Relationship.SUBLIST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("sublist at end")
    public void sublistAtEnd() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(3, 4, 5), List.of(0, 1, 2, 3, 4, 5));
        assertThat(relationship).isEqualTo(Relationship.SUBLIST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("at start of superlist")
    public void atStartOfSuperlist() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(0, 1, 2, 3, 4, 5), List.of(0, 1, 2));
        assertThat(relationship).isEqualTo(Relationship.SUPERLIST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("in middle of superlist")
    public void inMiddleOfSuperlist() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(0, 1, 2, 3, 4, 5), List.of(2, 3));
        assertThat(relationship).isEqualTo(Relationship.SUPERLIST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("at end of superlist")
    public void atEndOfSuperlist() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(0, 1, 2, 3, 4, 5), List.of(3, 4, 5));
        assertThat(relationship).isEqualTo(Relationship.SUPERLIST);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("first list missing element from second list")
    public void firstListMissingElementFromSecondList() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(1, 3), List.of(1, 2, 3));
        assertThat(relationship).isEqualTo(Relationship.UNEQUAL);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("second list missing element from first list")
    public void secondListMissingElementFromFirstList() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(1, 2, 3), List.of(1, 3));
        assertThat(relationship).isEqualTo(Relationship.UNEQUAL);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("first list missing additional digits from second list")
    public void firstListMissingAdditionalDigitsFromSecondList() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(1, 2), List.of(1, 22));
        assertThat(relationship).isEqualTo(Relationship.UNEQUAL);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("order matters to a list")
    public void orderMattersToAList() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(1, 2, 3), List.of(3, 2, 1));
        assertThat(relationship).isEqualTo(Relationship.UNEQUAL);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("same digits but different numbers")
    public void sameDigitsButDifferentNumbers() {
        Relationship relationship = new RelationshipComputer<Integer>()
                .computeRelationship(List.of(1, 0, 1), List.of(10, 1));
        assertThat(relationship).isEqualTo(Relationship.UNEQUAL);
    }

}
