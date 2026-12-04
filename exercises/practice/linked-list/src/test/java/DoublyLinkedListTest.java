import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class DoublyLinkedListTest {

    @Test
    @DisplayName("pop gets element from the list")
    public void popGetsElementFromTheList() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.push(7);
        assertThat(list.pop()).isEqualTo(7);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("push/pop respectively add/remove at the end of the list")
    public void pushPopRespectivelyAddRemoveAtTheEndOfTheList() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.push(11);
        list.push(13);
        assertThat(list.pop()).isEqualTo(13);
        assertThat(list.pop()).isEqualTo(11);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shift gets an element from the list")
    public void shiftGetsAnElementFromTheList() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.push(17);
        assertThat(list.shift()).isEqualTo(17);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shift gets first element from the list")
    public void shiftGetsFirstElementFromTheList() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.push(23);
        list.push(5);
        assertThat(list.shift()).isEqualTo(23);
        assertThat(list.shift()).isEqualTo(5);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("unshift adds element at start of the list")
    public void unshiftAddsElementAtStartOfTheList() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.unshift(23);
        list.unshift(5);
        assertThat(list.shift()).isEqualTo(5);
        assertThat(list.shift()).isEqualTo(23);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("pop, push, shift, and unshift can be used in any order")
    public void popPushShiftAndUnshiftCanBeUsedInAnyOrder() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.push(1);
        list.push(2);
        assertThat(list.pop()).isEqualTo(2);
        list.push(3);
        assertThat(list.shift()).isEqualTo(1);
        list.unshift(4);
        list.push(5);
        assertThat(list.shift()).isEqualTo(4);
        assertThat(list.pop()).isEqualTo(5);
        assertThat(list.shift()).isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("popping to empty doesn't break the list")
    public void poppingToEmptyDoesnTBreakTheList() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.push(41);
        list.push(59);
        list.pop();
        list.pop();
        list.push(47);
        assertThat(list.pop()).isEqualTo(47);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("shifting to empty doesn't break the list")
    public void shiftingToEmptyDoesnTBreakTheList() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.push(41);
        list.push(59);
        list.shift();
        list.shift();
        list.push(47);
        assertThat(list.shift()).isEqualTo(47);
    }

}
