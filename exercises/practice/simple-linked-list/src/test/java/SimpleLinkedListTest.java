import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

public class SimpleLinkedListTest {

    @Test
    @DisplayName("count -> Empty list has length of zero")
    public void countEmptyListHasLengthOfZero() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>();
        assertThat(list.size()).isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("count -> Singleton list has length of one")
    public void countSingletonListHasLengthOfOne() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1});
        assertThat(list.size()).isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("count -> Non-empty list has correct length")
    public void countNonEmptyListHasCorrectLength() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2, 3});
        assertThat(list.size()).isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("pop -> Pop from empty list is an error")
    public void popPopFromEmptyListIsAnError() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>();
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(list::pop);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("pop -> Can pop from singleton list")
    public void popCanPopFromSingletonList() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1});
        assertThat(list.pop()).isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("pop -> Can pop from non-empty list")
    public void popCanPopFromNonEmptyList() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2});
        assertThat(list.pop()).isEqualTo(2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("pop -> Can pop multiple items")
    public void popCanPopMultipleItems() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2});
        assertThat(list.pop()).isEqualTo(2);
        assertThat(list.pop()).isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("pop -> Pop updates the count")
    public void popPopUpdatesTheCount() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2});
        assertThat(list.size()).isEqualTo(2);
        assertThat(list.pop()).isEqualTo(2);
        assertThat(list.size()).isEqualTo(1);
        assertThat(list.pop()).isEqualTo(1);
        assertThat(list.size()).isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("push -> Can push to an empty list")
    public void pushCanPushToAnEmptyList() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>();
        list.push(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("push -> Can push to a non-empty list")
    public void pushCanPushToANonEmptyList() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2});
        list.push(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("push -> Push updates count")
    public void pushPushUpdatesCount() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2});
        list.push(3);
        assertThat(list.size()).isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("push -> Push and pop")
    public void pushPushAndPop() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>();
        list.push(1);
        list.push(2);
        assertThat(list.pop()).isEqualTo(2);
        list.push(3);
        assertThat(list.size()).isEqualTo(2);
        assertThat(list.pop()).isEqualTo(3);
        assertThat(list.pop()).isEqualTo(1);
        assertThat(list.size()).isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("peek -> Peek on empty list is an error")
    public void peekPeekOnEmptyListIsAnError() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>();
        assertThatExceptionOfType(NoSuchElementException.class).isThrownBy(list::peek);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("peek -> Can peek on singleton list")
    public void peekCanPeekOnSingletonList() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1});
        assertThat(list.peek()).isEqualTo(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("peek -> Can peek on non-empty list")
    public void peekCanPeekOnNonEmptyList() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2});
        assertThat(list.peek()).isEqualTo(2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("peek -> Peek does not change the count")
    public void peekPeekDoesNotChangeTheCount() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2});
        assertThat(list.peek()).isEqualTo(2);
        assertThat(list.size()).isEqualTo(2);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("peek -> Can peek after a pop and push")
    public void peekCanPeekAfterAPopAndPush() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>();
        list.push(1);
        list.push(2);
        assertThat(list.peek()).isEqualTo(2);
        assertThat(list.pop()).isEqualTo(2);
        assertThat(list.peek()).isEqualTo(1);
        list.push(3);
        assertThat(list.peek()).isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("toList LIFO -> Empty linked list to list is empty")
    public void tolistLifoEmptyLinkedListToListIsEmpty() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>();
        assertThat(list.toList()).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("toList LIFO -> To list with multiple values")
    public void tolistLifoToListWithMultipleValues() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2, 3});
        assertThat(list.toList()).containsExactly(3, 2, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("toList LIFO -> To list after a pop")
    public void tolistLifoToListAfterAPop() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>();
        list.push(1);
        list.push(2);
        list.push(3);
        assertThat(list.pop()).isEqualTo(3);
        list.push(4);
        assertThat(list.toList()).containsExactly(4, 2, 1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reverse -> Reversed empty list has same values")
    public void reverseReversedEmptyListHasSameValues() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>();
        list.reverse();
        assertThat(list.toList()).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reverse -> Reversed singleton list is same list")
    public void reverseReversedSingletonListIsSameList() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1});
        list.reverse();
        assertThat(list.toList()).containsExactly(1);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reverse -> Reversed non-empty list is reversed")
    public void reverseReversedNonEmptyListIsReversed() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2, 3});
        list.reverse();
        assertThat(list.size()).isEqualTo(3);
        assertThat(list.pop()).isEqualTo(1);
        assertThat(list.pop()).isEqualTo(2);
        assertThat(list.pop()).isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("reverse -> Double reverse")
    public void reverseDoubleReverse() {
        SimpleLinkedList<Integer> list = new SimpleLinkedList<>(new Integer[]{1, 2, 3});
        list.reverse();
        list.reverse();
        assertThat(list.pop()).isEqualTo(3);
        assertThat(list.pop()).isEqualTo(2);
        assertThat(list.pop()).isEqualTo(1);
    }

}
