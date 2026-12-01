import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class BinarySearchTreeTest {

    @Test
    @DisplayName("data is retained")
    public void dataIsRetained() {
        BinarySearchTree<String> binarySearchTree = new BinarySearchTree<>();
        binarySearchTree.insert("4");
        BinarySearchTree.Node<String> root = binarySearchTree.getRoot();
        assertThat(root).isNotNull();
        assertThat(root.getData()).isEqualTo("4");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("insert data at proper node -> smaller number at left node")
    public void insertDataAtProperNodeSmallerNumberAtLeftNode() {
        BinarySearchTree<String> binarySearchTree = new BinarySearchTree<>();
        binarySearchTree.insert("4");
        binarySearchTree.insert("2");
        BinarySearchTree.Node<String> root = binarySearchTree.getRoot();
        assertThat(root).isNotNull();
        assertThat(root.getData()).isEqualTo("4");
        BinarySearchTree.Node<String> left = root.getLeft();
        assertThat(left).isNotNull();
        assertThat(left.getData()).isEqualTo("2");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("insert data at proper node -> same number at left node")
    public void insertDataAtProperNodeSameNumberAtLeftNode() {
        BinarySearchTree<String> binarySearchTree = new BinarySearchTree<>();
        binarySearchTree.insert("4");
        binarySearchTree.insert("4");
        BinarySearchTree.Node<String> root = binarySearchTree.getRoot();
        assertThat(root).isNotNull();
        assertThat(root.getData()).isEqualTo("4");
        BinarySearchTree.Node<String> left = root.getLeft();
        assertThat(left).isNotNull();
        assertThat(left.getData()).isEqualTo("4");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("insert data at proper node -> greater number at right node")
    public void insertDataAtProperNodeGreaterNumberAtRightNode() {
        BinarySearchTree<String> binarySearchTree = new BinarySearchTree<>();
        binarySearchTree.insert("4");
        binarySearchTree.insert("5");
        BinarySearchTree.Node<String> root = binarySearchTree.getRoot();
        assertThat(root).isNotNull();
        assertThat(root.getData()).isEqualTo("4");
        BinarySearchTree.Node<String> right = root.getRight();
        assertThat(right).isNotNull();
        assertThat(right.getData()).isEqualTo("5");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can create complex tree")
    public void canCreateComplexTree() {
        BinarySearchTree<String> binarySearchTree = new BinarySearchTree<>();
        binarySearchTree.insert("4");
        binarySearchTree.insert("2");
        binarySearchTree.insert("6");
        binarySearchTree.insert("1");
        binarySearchTree.insert("3");
        binarySearchTree.insert("5");
        binarySearchTree.insert("7");
        assertThat(binarySearchTree.getAsLevelOrderList()).isEqualTo(List.of("4", "2", "6", "1", "3", "5", "7"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can sort data -> can sort single number")
    public void canSortDataCanSortSingleNumber() {
        BinarySearchTree<String> binarySearchTree = new BinarySearchTree<>();
        List<String> treeData = List.of("2");
        treeData.forEach(binarySearchTree::insert);
        assertThat(binarySearchTree.getAsSortedList()).isEqualTo(List.of("2"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can sort data -> can sort if second number is smaller than first")
    public void canSortDataCanSortIfSecondNumberIsSmallerThanFirst() {
        BinarySearchTree<String> binarySearchTree = new BinarySearchTree<>();
        List<String> treeData = List.of("2", "1");
        treeData.forEach(binarySearchTree::insert);
        assertThat(binarySearchTree.getAsSortedList()).isEqualTo(List.of("1", "2"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can sort data -> can sort if second number is same as first")
    public void canSortDataCanSortIfSecondNumberIsSameAsFirst() {
        BinarySearchTree<String> binarySearchTree = new BinarySearchTree<>();
        List<String> treeData = List.of("2", "2");
        treeData.forEach(binarySearchTree::insert);
        assertThat(binarySearchTree.getAsSortedList()).isEqualTo(List.of("2", "2"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can sort data -> can sort if second number is greater than first")
    public void canSortDataCanSortIfSecondNumberIsGreaterThanFirst() {
        BinarySearchTree<String> binarySearchTree = new BinarySearchTree<>();
        List<String> treeData = List.of("2", "3");
        treeData.forEach(binarySearchTree::insert);
        assertThat(binarySearchTree.getAsSortedList()).isEqualTo(List.of("2", "3"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("can sort data -> can sort complex tree")
    public void canSortDataCanSortComplexTree() {
        BinarySearchTree<String> binarySearchTree = new BinarySearchTree<>();
        List<String> treeData = List.of("2", "1", "3", "6", "7", "5");
        treeData.forEach(binarySearchTree::insert);
        assertThat(binarySearchTree.getAsSortedList()).isEqualTo(List.of("1", "2", "3", "5", "6", "7"));
    }

}
