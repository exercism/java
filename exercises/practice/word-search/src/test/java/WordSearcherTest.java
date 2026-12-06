import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class WordSearcherTest {

    @Test
    @DisplayName("Should accept an initial game grid and a target search word")
    public void shouldAcceptAnInitialGameGridAndATargetSearchWord() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{"jefblpepre".toCharArray()};
        Set<String> wordsToSearchFor = Set.of("clojure");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.empty());
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate one word written left to right")
    public void shouldLocateOneWordWrittenLeftToRight() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{"clojurermt".toCharArray()};
        Set<String> wordsToSearchFor = Set.of("clojure");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 1),
                new Pair(7, 1)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate the same word written left to right in a different position")
    public void shouldLocateTheSameWordWrittenLeftToRightInADifferentPosition() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{"mtclojurer".toCharArray()};
        Set<String> wordsToSearchFor = Set.of("clojure");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(3, 1),
                new Pair(9, 1)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate a different left to right word")
    public void shouldLocateADifferentLeftToRightWord() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{"coffeelplx".toCharArray()};
        Set<String> wordsToSearchFor = Set.of("coffee");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("coffee", Optional.of(new WordLocation(
                new Pair(1, 1),
                new Pair(6, 1)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate that different left to right word in a different position")
    public void shouldLocateThatDifferentLeftToRightWordInADifferentPosition() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{"xcoffeezlp".toCharArray()};
        Set<String> wordsToSearchFor = Set.of("coffee");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("coffee", Optional.of(new WordLocation(
                new Pair(2, 1),
                new Pair(7, 1)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate a left to right word in two line grid")
    public void shouldLocateALeftToRightWordInTwoLineGrid() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{"jefblpepre".toCharArray(), "tclojurerm".toCharArray()};
        Set<String> wordsToSearchFor = Set.of("clojure");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(2, 2),
                new Pair(8, 2)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate a left to right word in three line grid")
    public void shouldLocateALeftToRightWordInThreeLineGrid() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "camdcimgtc".toCharArray(),
                "jefblpepre".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of("clojure");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 3),
                new Pair(7, 3)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate a left to right word in ten line grid")
    public void shouldLocateALeftToRightWordInTenLineGrid() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "screeaumgr".toCharArray(),
                "alxhpburyi".toCharArray(),
                "jalaycalmp".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of("clojure");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 10),
                new Pair(7, 10)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate that left to right word in a different position in a ten line grid")
    public void shouldLocateThatLeftToRightWordInADifferentPositionInATenLineGrid() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "screeaumgr".toCharArray(),
                "alxhpburyi".toCharArray(),
                "clojurermt".toCharArray(),
                "jalaycalmp".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of("clojure");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 9),
                new Pair(7, 9)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate a different left to right word in a ten line grid")
    public void shouldLocateADifferentLeftToRightWordInATenLineGrid() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "fortranftw".toCharArray(),
                "alxhpburyi".toCharArray(),
                "clojurermt".toCharArray(),
                "jalaycalmp".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of("fortran");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("fortran", Optional.of(new WordLocation(
                new Pair(1, 7),
                new Pair(7, 7)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate multiple words")
    public void shouldLocateMultipleWords() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "fortranftw".toCharArray(),
                "alxhpburyi".toCharArray(),
                "jalaycalmp".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of("fortran", "clojure");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 10),
                new Pair(7, 10)
        )));
        expectedLocations.put("fortran", Optional.of(new WordLocation(
                new Pair(1, 7),
                new Pair(7, 7)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate a single word written right to left")
    public void shouldLocateASingleWordWrittenRightToLeft() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{"rixilelhrs".toCharArray()};
        Set<String> wordsToSearchFor = Set.of("elixir");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("elixir", Optional.of(new WordLocation(
                new Pair(6, 1),
                new Pair(1, 1)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate multiple words written in different horizontal directions")
    public void shouldLocateMultipleWordsWrittenInDifferentHorizontalDirections() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "screeaumgr".toCharArray(),
                "alxhpburyi".toCharArray(),
                "jalaycalmp".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of("elixir", "clojure");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 10),
                new Pair(7, 10)
        )));
        expectedLocations.put("elixir", Optional.of(new WordLocation(
                new Pair(6, 5),
                new Pair(1, 5)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate words written top to bottom")
    public void shouldLocateWordsWrittenTopToBottom() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "screeaumgr".toCharArray(),
                "alxhpburyi".toCharArray(),
                "jalaycalmp".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of("clojure", "elixir", "ecmascript");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 10),
                new Pair(7, 10)
        )));
        expectedLocations.put("elixir", Optional.of(new WordLocation(
                new Pair(6, 5),
                new Pair(1, 5)
        )));
        expectedLocations.put("ecmascript", Optional.of(new WordLocation(
                new Pair(10, 1),
                new Pair(10, 10)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate words written bottom to top")
    public void shouldLocateWordsWrittenBottomToTop() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "screeaumgr".toCharArray(),
                "alxhpburyi".toCharArray(),
                "jalaycalmp".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of(
            "clojure",
            "elixir",
            "ecmascript",
            "rust"
        );
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 10),
                new Pair(7, 10)
        )));
        expectedLocations.put("elixir", Optional.of(new WordLocation(
                new Pair(6, 5),
                new Pair(1, 5)
        )));
        expectedLocations.put("ecmascript", Optional.of(new WordLocation(
                new Pair(10, 1),
                new Pair(10, 10)
        )));
        expectedLocations.put("rust", Optional.of(new WordLocation(
                new Pair(9, 5),
                new Pair(9, 2)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate words written top left to bottom right")
    public void shouldLocateWordsWrittenTopLeftToBottomRight() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "screeaumgr".toCharArray(),
                "alxhpburyi".toCharArray(),
                "jalaycalmp".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of(
            "clojure",
            "elixir",
            "ecmascript",
            "rust",
            "java"
        );
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 10),
                new Pair(7, 10)
        )));
        expectedLocations.put("elixir", Optional.of(new WordLocation(
                new Pair(6, 5),
                new Pair(1, 5)
        )));
        expectedLocations.put("ecmascript", Optional.of(new WordLocation(
                new Pair(10, 1),
                new Pair(10, 10)
        )));
        expectedLocations.put("rust", Optional.of(new WordLocation(
                new Pair(9, 5),
                new Pair(9, 2)
        )));
        expectedLocations.put("java", Optional.of(new WordLocation(
                new Pair(1, 1),
                new Pair(4, 4)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate words written bottom right to top left")
    public void shouldLocateWordsWrittenBottomRightToTopLeft() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "screeaumgr".toCharArray(),
                "alxhpburyi".toCharArray(),
                "jalaycalmp".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of(
            "clojure",
            "elixir",
            "ecmascript",
            "rust",
            "java",
            "lua"
        );
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 10),
                new Pair(7, 10)
        )));
        expectedLocations.put("elixir", Optional.of(new WordLocation(
                new Pair(6, 5),
                new Pair(1, 5)
        )));
        expectedLocations.put("ecmascript", Optional.of(new WordLocation(
                new Pair(10, 1),
                new Pair(10, 10)
        )));
        expectedLocations.put("rust", Optional.of(new WordLocation(
                new Pair(9, 5),
                new Pair(9, 2)
        )));
        expectedLocations.put("java", Optional.of(new WordLocation(
                new Pair(1, 1),
                new Pair(4, 4)
        )));
        expectedLocations.put("lua", Optional.of(new WordLocation(
                new Pair(8, 9),
                new Pair(6, 7)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate words written bottom left to top right")
    public void shouldLocateWordsWrittenBottomLeftToTopRight() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "screeaumgr".toCharArray(),
                "alxhpburyi".toCharArray(),
                "jalaycalmp".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of(
            "clojure",
            "elixir",
            "ecmascript",
            "rust",
            "java",
            "lua",
            "lisp"
        );
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 10),
                new Pair(7, 10)
        )));
        expectedLocations.put("elixir", Optional.of(new WordLocation(
                new Pair(6, 5),
                new Pair(1, 5)
        )));
        expectedLocations.put("ecmascript", Optional.of(new WordLocation(
                new Pair(10, 1),
                new Pair(10, 10)
        )));
        expectedLocations.put("rust", Optional.of(new WordLocation(
                new Pair(9, 5),
                new Pair(9, 2)
        )));
        expectedLocations.put("java", Optional.of(new WordLocation(
                new Pair(1, 1),
                new Pair(4, 4)
        )));
        expectedLocations.put("lua", Optional.of(new WordLocation(
                new Pair(8, 9),
                new Pair(6, 7)
        )));
        expectedLocations.put("lisp", Optional.of(new WordLocation(
                new Pair(3, 6),
                new Pair(6, 3)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should locate words written top right to bottom left")
    public void shouldLocateWordsWrittenTopRightToBottomLeft() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "screeaumgr".toCharArray(),
                "alxhpburyi".toCharArray(),
                "jalaycalmp".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of(
            "clojure",
            "elixir",
            "ecmascript",
            "rust",
            "java",
            "lua",
            "lisp",
            "ruby"
        );
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 10),
                new Pair(7, 10)
        )));
        expectedLocations.put("elixir", Optional.of(new WordLocation(
                new Pair(6, 5),
                new Pair(1, 5)
        )));
        expectedLocations.put("ecmascript", Optional.of(new WordLocation(
                new Pair(10, 1),
                new Pair(10, 10)
        )));
        expectedLocations.put("rust", Optional.of(new WordLocation(
                new Pair(9, 5),
                new Pair(9, 2)
        )));
        expectedLocations.put("java", Optional.of(new WordLocation(
                new Pair(1, 1),
                new Pair(4, 4)
        )));
        expectedLocations.put("lua", Optional.of(new WordLocation(
                new Pair(8, 9),
                new Pair(6, 7)
        )));
        expectedLocations.put("lisp", Optional.of(new WordLocation(
                new Pair(3, 6),
                new Pair(6, 3)
        )));
        expectedLocations.put("ruby", Optional.of(new WordLocation(
                new Pair(8, 6),
                new Pair(5, 9)
        )));
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should fail to locate a word that is not in the puzzle")
    public void shouldFailToLocateAWordThatIsNotInThePuzzle() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "jefblpepre".toCharArray(),
                "camdcimgtc".toCharArray(),
                "oivokprjsm".toCharArray(),
                "pbwasqroua".toCharArray(),
                "rixilelhrs".toCharArray(),
                "wolcqlirpc".toCharArray(),
                "screeaumgr".toCharArray(),
                "alxhpburyi".toCharArray(),
                "jalaycalmp".toCharArray(),
                "clojurermt".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of(
            "clojure",
            "elixir",
            "ecmascript",
            "rust",
            "java",
            "lua",
            "lisp",
            "ruby",
            "haskell"
        );
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("clojure", Optional.of(new WordLocation(
                new Pair(1, 10),
                new Pair(7, 10)
        )));
        expectedLocations.put("elixir", Optional.of(new WordLocation(
                new Pair(6, 5),
                new Pair(1, 5)
        )));
        expectedLocations.put("ecmascript", Optional.of(new WordLocation(
                new Pair(10, 1),
                new Pair(10, 10)
        )));
        expectedLocations.put("rust", Optional.of(new WordLocation(
                new Pair(9, 5),
                new Pair(9, 2)
        )));
        expectedLocations.put("java", Optional.of(new WordLocation(
                new Pair(1, 1),
                new Pair(4, 4)
        )));
        expectedLocations.put("lua", Optional.of(new WordLocation(
                new Pair(8, 9),
                new Pair(6, 7)
        )));
        expectedLocations.put("lisp", Optional.of(new WordLocation(
                new Pair(3, 6),
                new Pair(6, 3)
        )));
        expectedLocations.put("ruby", Optional.of(new WordLocation(
                new Pair(8, 6),
                new Pair(5, 9)
        )));
        expectedLocations.put("haskell", Optional.empty());
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should fail to locate words that are not on horizontal, vertical, or diagonal lines")
    public void shouldFailToLocateWordsThatAreNotOnHorizontalVerticalOrDiagonalLi() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{"abc".toCharArray(), "def".toCharArray()};
        Set<String> wordsToSearchFor = Set.of(
            "aef",
            "ced",
            "abf",
            "cbd"
        );
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("aef", Optional.empty());
        expectedLocations.put("ced", Optional.empty());
        expectedLocations.put("abf", Optional.empty());
        expectedLocations.put("cbd", Optional.empty());
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should not concatenate different lines to find a horizontal word")
    public void shouldNotConcatenateDifferentLinesToFindAHorizontalWord() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{"abceli".toCharArray(), "xirdfg".toCharArray()};
        Set<String> wordsToSearchFor = Set.of("elixir");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("elixir", Optional.empty());
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should not wrap around horizontally to find a word")
    public void shouldNotWrapAroundHorizontallyToFindAWord() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{"silabcdefp".toCharArray()};
        Set<String> wordsToSearchFor = Set.of("lisp");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("lisp", Optional.empty());
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Should not wrap around vertically to find a word")
    public void shouldNotWrapAroundVerticallyToFindAWord() {
        WordSearcher wordSearcher = new WordSearcher();
        char[][] grid = new char[][]{
                "s".toCharArray(),
                "u".toCharArray(),
                "r".toCharArray(),
                "a".toCharArray(),
                "b".toCharArray(),
                "c".toCharArray(),
                "t".toCharArray()
        };
        Set<String> wordsToSearchFor = Set.of("rust");
        Map<String, Optional<WordLocation>> expectedLocations = new HashMap<>();
        expectedLocations.put("rust", Optional.empty());
        Map<String, Optional<WordLocation>> actualLocations = wordSearcher.search(wordsToSearchFor, grid);
        assertThat(actualLocations).isEqualTo(expectedLocations);
    }

}
