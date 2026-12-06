import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class BuildTreeTest {

    @Test
    @DisplayName("empty list")
    public void emptyList() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        TreeNode root = new BuildTree().buildTree(records);
        assertThat(root).isNull();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("single record")
    public void singleRecord() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(0, 0));
        TreeNode root = new BuildTree().buildTree(records);
        assertThat(root).isNotNull();
        assertNode(root, 0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("three records in order")
    public void threeRecordsInOrder() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(0, 0));
        records.add(new Record(1, 0));
        records.add(new Record(2, 0));
        TreeNode root = new BuildTree().buildTree(records);
        assertThat(root).isNotNull();
        assertNode(root, 0, 1, 2);
        assertNode(root.getChildren().get(0), 1);
        assertNode(root.getChildren().get(1), 2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("three records in reverse order")
    public void threeRecordsInReverseOrder() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(2, 0));
        records.add(new Record(1, 0));
        records.add(new Record(0, 0));
        TreeNode root = new BuildTree().buildTree(records);
        assertThat(root).isNotNull();
        assertNode(root, 0, 1, 2);
        assertNode(root.getChildren().get(0), 1);
        assertNode(root.getChildren().get(1), 2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("more than two children")
    public void moreThanTwoChildren() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(0, 0));
        records.add(new Record(1, 0));
        records.add(new Record(2, 0));
        records.add(new Record(3, 0));
        TreeNode root = new BuildTree().buildTree(records);
        assertThat(root).isNotNull();
        assertNode(root, 0, 1, 2, 3);
        assertNode(root.getChildren().get(0), 1);
        assertNode(root.getChildren().get(1), 2);
        assertNode(root.getChildren().get(2), 3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("binary tree")
    public void binaryTree() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(5, 1));
        records.add(new Record(3, 2));
        records.add(new Record(2, 0));
        records.add(new Record(4, 1));
        records.add(new Record(1, 0));
        records.add(new Record(0, 0));
        records.add(new Record(6, 2));
        TreeNode root = new BuildTree().buildTree(records);
        assertThat(root).isNotNull();
        assertNode(root, 0, 1, 2);
        assertNode(root.getChildren().get(0), 1, 4, 5);
        assertNode(root.getChildren().get(0).getChildren().get(0), 4);
        assertNode(root.getChildren().get(0).getChildren().get(1), 5);
        assertNode(root.getChildren().get(1), 2, 3, 6);
        assertNode(root.getChildren().get(1).getChildren().get(0), 3);
        assertNode(root.getChildren().get(1).getChildren().get(1), 6);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("unbalanced tree")
    public void unbalancedTree() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(5, 2));
        records.add(new Record(3, 2));
        records.add(new Record(2, 0));
        records.add(new Record(4, 1));
        records.add(new Record(1, 0));
        records.add(new Record(0, 0));
        records.add(new Record(6, 2));
        TreeNode root = new BuildTree().buildTree(records);
        assertThat(root).isNotNull();
        assertNode(root, 0, 1, 2);
        assertNode(root.getChildren().get(0), 1, 4);
        assertNode(root.getChildren().get(0).getChildren().get(0), 4);
        assertNode(root.getChildren().get(1), 2, 3, 5, 6);
        assertNode(root.getChildren().get(1).getChildren().get(0), 3);
        assertNode(root.getChildren().get(1).getChildren().get(1), 5);
        assertNode(root.getChildren().get(1).getChildren().get(2), 6);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one root node and has parent")
    public void oneRootNodeAndHasParent() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(0, 1));
        assertThatExceptionOfType(InvalidRecordsException.class)
                .isThrownBy(() -> new BuildTree().buildTree(records));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("root node has parent")
    public void rootNodeHasParent() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(0, 1));
        records.add(new Record(1, 0));
        assertThatExceptionOfType(InvalidRecordsException.class)
                .isThrownBy(() -> new BuildTree().buildTree(records));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("no root node")
    public void noRootNode() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(1, 0));
        records.add(new Record(2, 0));
        assertThatExceptionOfType(InvalidRecordsException.class)
                .isThrownBy(() -> new BuildTree().buildTree(records));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("duplicate node")
    public void duplicateNode() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(0, 0));
        records.add(new Record(1, 0));
        records.add(new Record(1, 0));
        assertThatExceptionOfType(InvalidRecordsException.class)
                .isThrownBy(() -> new BuildTree().buildTree(records));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("duplicate root")
    public void duplicateRoot() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(0, 0));
        records.add(new Record(0, 0));
        assertThatExceptionOfType(InvalidRecordsException.class)
                .isThrownBy(() -> new BuildTree().buildTree(records));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("non-continuous")
    public void nonContinuous() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(2, 0));
        records.add(new Record(4, 2));
        records.add(new Record(1, 0));
        records.add(new Record(0, 0));
        assertThatExceptionOfType(InvalidRecordsException.class)
                .isThrownBy(() -> new BuildTree().buildTree(records));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("cycle directly")
    public void cycleDirectly() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(5, 2));
        records.add(new Record(3, 2));
        records.add(new Record(2, 2));
        records.add(new Record(4, 1));
        records.add(new Record(1, 0));
        records.add(new Record(0, 0));
        records.add(new Record(6, 3));
        assertThatExceptionOfType(InvalidRecordsException.class)
                .isThrownBy(() -> new BuildTree().buildTree(records));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("cycle indirectly")
    public void cycleIndirectly() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(5, 2));
        records.add(new Record(3, 2));
        records.add(new Record(2, 6));
        records.add(new Record(4, 1));
        records.add(new Record(1, 0));
        records.add(new Record(0, 0));
        records.add(new Record(6, 3));
        assertThatExceptionOfType(InvalidRecordsException.class)
                .isThrownBy(() -> new BuildTree().buildTree(records));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("higher id parent of lower id")
    public void higherIdParentOfLowerId() throws InvalidRecordsException {
        ArrayList<Record> records = new ArrayList<>();
        records.add(new Record(0, 0));
        records.add(new Record(2, 0));
        records.add(new Record(1, 2));
        assertThatExceptionOfType(InvalidRecordsException.class)
                .isThrownBy(() -> new BuildTree().buildTree(records));
    }

    private void assertNode(TreeNode actual, int expectedId, int... expectedChildren) {
        assertThat(actual.getNodeId()).isEqualTo(expectedId);
        assertThat(actual.getChildren()).hasSize(expectedChildren.length);
        for (int i = 0; i < expectedChildren.length; i++) {
            assertThat(actual.getChildren().get(i).getNodeId()).isEqualTo(expectedChildren[i]);
        }
    }
}
