import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class ZipperTest {

    Zipper zipper;
    BinaryTree binaryTree;

    @BeforeEach
    public void setup() {
        zipper = new Zipper(1);
        binaryTree = new BinaryTree(zipper);

        zipper.setLeft(new Zipper(2));
        zipper.left.setRight(new Zipper(3));

        zipper.setRight(new Zipper(4));
    }

    @Test
    @DisplayName("data is retained")
    public void dataIsRetained() {
        assertThat(zipper.toTree()).isEqualTo(binaryTree);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("left, right and value")
    public void leftRightAndValue() {
        zipper = binaryTree.getRoot();
        assertThat(zipper.left.right.getValue()).isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("dead end")
    public void deadEnd() {
        zipper = binaryTree.getRoot();
        assertThat(zipper.left.left).isNull();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("tree from deep focus")
    public void treeFromDeepFocus() {
        zipper = binaryTree.getRoot();
        assertThat(zipper.left.right.toTree()).isEqualTo(binaryTree);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("traversing up from top")
    public void traversingUpFromTop() {
        zipper = binaryTree.getRoot();
        assertThat(zipper.up).isNull();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("left, right, and up")
    public void leftRightAndUp() {
        zipper = binaryTree.getRoot();
        assertThat(zipper.left.up.right.up.left.right.getValue()).isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("test ability to descend multiple levels and return")
    public void testAbilityToDescendMultipleLevelsAndReturn() {
        zipper = binaryTree.getRoot();
        assertThat(zipper.left.right.up.up.getValue()).isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("set_value")
    public void setValue() {
        zipper = binaryTree.getRoot();
        zipper = zipper.left;
        zipper.setValue(5);
        String expected =
                "value: 1, " +
                "left: { value: 5, " +
                "left: null, " +
                "right: { value: 3, " +
                "left: null, " +
                "right: null } }, " +
                "right: { value: 4, " +
                "left: null, " +
                "right: null }";
        assertThat(zipper.toTree().printTree()).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("set_value after traversing up")
    public void setValueAfterTraversingUp() {
        zipper = binaryTree.getRoot();
        zipper = zipper.left.right.up;
        zipper.setValue(5);
        String expected =
                "value: 1, " +
                "left: { value: 5, " +
                "left: null, " +
                "right: { value: 3, " +
                "left: null, " +
                "right: null } }, " +
                "right: { value: 4, " +
                "left: null, " +
                "right: null }";
        assertThat(zipper.toTree().printTree()).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("set_left with leaf")
    public void setLeftWithLeaf() {
        zipper = binaryTree.getRoot();
        zipper = zipper.left;
        zipper.setLeft(new Zipper(5));
        String expected =
                "value: 1, " +
                "left: { value: 2, " +
                "left: { value: 5, " +
                "left: null, " +
                "right: null }, " +
                "right: { value: 3, " +
                "left: null, " +
                "right: null } }, " +
                "right: { value: 4, " +
                "left: null, " +
                "right: null }";
        assertThat(zipper.toTree().printTree()).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("set_right with null")
    public void setRightWithNull() {
        zipper = binaryTree.getRoot();
        zipper = zipper.left;
        zipper.setRight(null);
        String expected =
                "value: 1, " +
                "left: { value: 2, " +
                "left: null, " +
                "right: null }, " +
                "right: { value: 4, " +
                "left: null, " +
                "right: null }";
        assertThat(zipper.toTree().printTree()).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("set_right with subtree")
    public void setRightWithSubtree() {
        BinaryTree subtree = new BinaryTree(6);
        subtree.getRoot().setLeft(new Zipper(7));
        subtree.getRoot().setRight(new Zipper(8));
        zipper = binaryTree.getRoot();
        zipper.setRight(subtree.getRoot());
        String expected =
                "value: 1, " +
                "left: { value: 2, " +
                "left: null, " +
                "right: { value: 3, " +
                "left: null, " +
                "right: null } }, " +
                "right: { value: 6, " +
                "left: { value: 7, " +
                "left: null, " +
                "right: null }, " +
                "right: { value: 8, " +
                "left: null, " +
                "right: null } }";
        assertThat(zipper.toTree().printTree()).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("set_value on deep focus")
    public void setValueOnDeepFocus() {
        zipper = binaryTree.getRoot();
        zipper = zipper.left.right;
        zipper.setValue(5);
        String expected =
                "value: 1, " +
                "left: { value: 2, " +
                "left: null, " +
                "right: { value: 5, " +
                "left: null, " +
                "right: null } }, " +
                "right: { value: 4, " +
                "left: null, " +
                "right: null }";
        assertThat(zipper.toTree().printTree()).isEqualTo(expected);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("different paths to same zipper")
    public void differentPathsToSameZipper() {
        Zipper zipper1 = binaryTree.getRoot().left.up.right;
        Zipper zipper2 = binaryTree.getRoot().right;
        assertThat(zipper1).isEqualTo(zipper2);
    }

}
