import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class AnagramTest {

    @Test
    @DisplayName("no matches")
    public void noMatches() {
        assertThat(new Anagram("diaper").match(List.of("hello", "world", "zombies", "pants")))
                .containsExactlyInAnyOrderElementsOf(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("detects two anagrams")
    public void detectsTwoAnagrams() {
        assertThat(new Anagram("solemn").match(List.of("lemons", "cherry", "melons")))
                .containsExactlyInAnyOrderElementsOf(List.of("lemons", "melons"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("does not detect anagram subsets")
    public void doesNotDetectAnagramSubsets() {
        assertThat(new Anagram("good").match(List.of("dog", "goody")))
                .containsExactlyInAnyOrderElementsOf(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("detects anagram")
    public void detectsAnagram() {
        assertThat(new Anagram("listen").match(List.of("enlists", "google", "inlets", "banana")))
                .containsExactlyInAnyOrderElementsOf(List.of("inlets"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("detects three anagrams")
    public void detectsThreeAnagrams() {
        assertThat(new Anagram("allergy").match(List.of(
                        "gallery",
                        "ballerina",
                        "regally",
                        "clergy",
                        "largely",
                        "leading"
                )))
                .containsExactlyInAnyOrderElementsOf(List.of("gallery", "regally", "largely"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("detects multiple anagrams with different case")
    public void detectsMultipleAnagramsWithDifferentCase() {
        assertThat(new Anagram("nose").match(List.of("Eons", "ONES")))
                .containsExactlyInAnyOrderElementsOf(List.of("Eons", "ONES"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("does not detect non-anagrams with identical checksum")
    public void doesNotDetectNonAnagramsWithIdenticalChecksum() {
        assertThat(new Anagram("mass").match(List.of("last")))
                .containsExactlyInAnyOrderElementsOf(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("detects anagrams case-insensitively")
    public void detectsAnagramsCaseInsensitively() {
        assertThat(new Anagram("Orchestra").match(List.of("cashregister", "Carthorse", "radishes")))
                .containsExactlyInAnyOrderElementsOf(List.of("Carthorse"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("detects anagrams using case-insensitive subject")
    public void detectsAnagramsUsingCaseInsensitiveSubject() {
        assertThat(new Anagram("Orchestra").match(List.of("cashregister", "carthorse", "radishes")))
                .containsExactlyInAnyOrderElementsOf(List.of("carthorse"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("detects anagrams using case-insensitive possible matches")
    public void detectsAnagramsUsingCaseInsensitivePossibleMatches() {
        assertThat(new Anagram("orchestra").match(List.of("cashregister", "Carthorse", "radishes")))
                .containsExactlyInAnyOrderElementsOf(List.of("Carthorse"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("does not detect an anagram if the original word is repeated")
    public void doesNotDetectAnAnagramIfTheOriginalWordIsRepeated() {
        assertThat(new Anagram("go").match(List.of("goGoGO")))
                .containsExactlyInAnyOrderElementsOf(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("anagrams must use all letters exactly once")
    public void anagramsMustUseAllLettersExactlyOnce() {
        assertThat(new Anagram("tapper").match(List.of("patter")))
                .containsExactlyInAnyOrderElementsOf(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("words are not anagrams of themselves")
    public void wordsAreNotAnagramsOfThemselves() {
        assertThat(new Anagram("BANANA").match(List.of("BANANA")))
                .containsExactlyInAnyOrderElementsOf(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("words are not anagrams of themselves even if letter case is partially different")
    public void wordsAreNotAnagramsOfThemselvesEvenIfLetterCaseIsPartiallyDiffere() {
        assertThat(new Anagram("BANANA").match(List.of("Banana")))
                .containsExactlyInAnyOrderElementsOf(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("words are not anagrams of themselves even if letter case is completely different")
    public void wordsAreNotAnagramsOfThemselvesEvenIfLetterCaseIsCompletelyDiffer() {
        assertThat(new Anagram("BANANA").match(List.of("banana")))
                .containsExactlyInAnyOrderElementsOf(List.of());
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("words other than themselves can be anagrams")
    public void wordsOtherThanThemselvesCanBeAnagrams() {
        assertThat(new Anagram("LISTEN").match(List.of("LISTEN", "Silent")))
                .containsExactlyInAnyOrderElementsOf(List.of("Silent"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("handles case of greek letters")
    public void handlesCaseOfGreekLetters() {
        assertThat(new Anagram("ΑΒΓ").match(List.of("ΒΓΑ", "ΒΓΔ", "γβα", "αβγ")))
                .containsExactlyInAnyOrderElementsOf(List.of("ΒΓΑ", "γβα"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("different characters may have the same bytes")
    public void differentCharactersMayHaveTheSameBytes() {
        assertThat(new Anagram("a⬂").match(List.of("€a")))
                .containsExactlyInAnyOrderElementsOf(List.of());
    }

}
