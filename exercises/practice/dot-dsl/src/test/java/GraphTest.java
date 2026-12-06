import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class GraphTest {

    @Test
    @DisplayName("empty graph")
    public void emptyGraph() {
        Graph graph = new Graph();

        assertThat(graph.getNodes()).isEmpty();
        assertThat(graph.getEdges()).isEmpty();
        assertThat(graph.getAttributes()).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("graph with one node")
    public void graphWithOneNode() {
        Graph graph = new Graph().node("a");

        assertThat(graph.getNodes()).containsExactly(new Node("a", Collections.emptyMap()));
        assertThat(graph.getEdges()).isEmpty();
        assertThat(graph.getAttributes()).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("graph with one node with attribute")
    public void graphWithOneNodeWithAttribute() {
        Graph graph = new Graph().node("a", Map.of("color", "green"));

        assertThat(graph.getNodes())
                .containsExactly(new Node("a", Map.of("color", "green")));
        assertThat(graph.getEdges()).isEmpty();
        assertThat(graph.getAttributes()).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("graph with one edge")
    public void graphWithOneEdge() {
        Graph graph = new Graph().edge("a", "b");

        assertThat(graph.getNodes()).isEmpty();
        assertThat(graph.getEdges())
                .containsExactly(new Edge("a", "b"));
        assertThat(graph.getAttributes()).isEmpty();
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("graph with one attribute")
    public void graphWithOneAttribute() {
        Graph graph = new Graph(Map.of("foo", "1"));

        assertThat(graph.getNodes()).isEmpty();
        assertThat(graph.getEdges()).isEmpty();
        assertThat(graph.getAttributes()).containsEntry("foo", "1");
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("graph with nodes, edges, and attributes")
    public void graphWithNodesEdgesAndAttributes() {
        Graph graph = new Graph(Map.of("foo", "1", "title", "Testing Attrs", "bar", "true"))
                .node("a", Map.of("color", "green"))
                .node("b", Map.of("label", "Beta!"))
                .edge("b", "c")
                .edge("a", "b", Map.of("color", "blue"));

        assertThat(graph.getNodes())
                .containsExactlyInAnyOrder(
                        new Node("a", Map.of("color", "green")),
                        new Node("b", Map.of("label", "Beta!")));
        assertThat(graph.getEdges())
                .containsExactlyInAnyOrder(
                        new Edge("b", "c"),
                        new Edge("a", "b", Map.of("color", "blue")));
        assertThat(graph.getAttributes())
                .containsExactlyInAnyOrderEntriesOf(
                        Map.of("foo", "1", "title", "Testing Attrs", "bar", "true"));
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("multiple edges on one line")
    public void multipleEdgesOnOneLine() {
        Graph graph = new Graph()
                .node("a")
                .node("b")
                .node("c")
                .node("d")
                .edge("a", "b", Map.of("style", "dotted"))
                .edge("b", "c", Map.of("style", "dotted"))
                .edge("c", "d", Map.of("style", "dotted"));

        assertThat(graph.getNodes())
                .containsExactlyInAnyOrder(
                        new Node("a"),
                        new Node("b"),
                        new Node("c"),
                        new Node("d"));
        assertThat(graph.getEdges())
                .containsExactlyInAnyOrder(
                        new Edge("a", "b", Map.of("style", "dotted")),
                        new Edge("b", "c", Map.of("style", "dotted")),
                        new Edge("c", "d", Map.of("style", "dotted")));
        assertThat(graph.getAttributes()).isEmpty();
    }

}
