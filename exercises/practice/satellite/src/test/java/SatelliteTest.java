import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class SatelliteTest {

    private Satellite satellite;

    @BeforeEach
    public void setUp() {
        satellite = new Satellite();
    }

    @Test
    @DisplayName("Empty tree")
    public void emptyTree() {
        List<Character> preorder = List.of();
        List<Character> inorder = List.of();

        Tree tree = satellite.treeFromTraversals(preorder, inorder);

        assertThat(tree.preorder()).containsExactlyElementsOf(preorder);
        assertThat(tree.inorder()).containsExactlyElementsOf(inorder);
        assertThat(tree.postorder()).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Tree with one item")
    public void treeWithOneItem() {
        List<Character> preorder = List.of('a');
        List<Character> inorder = List.of('a');

        Tree tree = satellite.treeFromTraversals(preorder, inorder);

        assertThat(tree.preorder()).containsExactlyElementsOf(preorder);
        assertThat(tree.inorder()).containsExactlyElementsOf(inorder);
        assertThat(tree.postorder()).containsExactly('a');
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Tree with many items")
    public void treeWithManyItems() {
        List<Character> preorder = List.of('a', 'i', 'x', 'f', 'r');
        List<Character> inorder = List.of('i', 'a', 'f', 'x', 'r');

        Tree tree = satellite.treeFromTraversals(preorder, inorder);

        assertThat(tree.preorder()).containsExactlyElementsOf(preorder);
        assertThat(tree.inorder()).containsExactlyElementsOf(inorder);
        assertThat(tree.postorder()).containsExactly('i', 'f', 'r', 'x', 'a');
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reject traversals of different length")
    public void rejectTraversalsOfDifferentLength() {
        List<Character> preorder = List.of('a', 'b');
        List<Character> inorder = List.of('b', 'a', 'r');

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> satellite.treeFromTraversals(preorder, inorder))
                .withMessage("traversals must have the same length");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reject inconsistent traversals of same length")
    public void rejectInconsistentTraversalsOfSameLength() {
        List<Character> preorder = List.of('x', 'y', 'z');
        List<Character> inorder = List.of('a', 'b', 'c');

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> satellite.treeFromTraversals(preorder, inorder))
                .withMessage("traversals must have the same elements");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Reject traversals with repeated items")
    public void rejectTraversalsWithRepeatedItems() {
        List<Character> preorder = List.of('a', 'b', 'a');
        List<Character> inorder = List.of('b', 'a', 'a');

        assertThatExceptionOfType(IllegalArgumentException.class)
                .isThrownBy(() -> satellite.treeFromTraversals(preorder, inorder))
                .withMessage("traversals must contain unique items");
    }

}
