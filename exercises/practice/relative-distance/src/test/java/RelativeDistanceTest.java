import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class RelativeDistanceTest {

    @Test
    @DisplayName("Direct parent-child relation")
    public void directParentChildRelation() {
        Map<String, List<String>> familyTree = Map.of("Vera", List.of("Tomoko"), "Tomoko", List.of("Aditi"));
        RelativeDistance rd = new RelativeDistance(familyTree);

        assertThat(rd.degreeOfSeparation("Vera", "Tomoko"))

                .isEqualTo(1);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Sibling relationship")
    public void siblingRelationship() {
        Map<String, List<String>> familyTree = Map.of("Dalia", List.of("Olga", "Yassin"));
        RelativeDistance rd = new RelativeDistance(familyTree);

        assertThat(rd.degreeOfSeparation("Olga", "Yassin"))

                .isEqualTo(1);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Two degrees of separation, grandchild")
    public void twoDegreesOfSeparationGrandchild() {
        Map<String, List<String>> familyTree = Map.of("Khadija", List.of("Mateo"), "Mateo", List.of("Rami"));
        RelativeDistance rd = new RelativeDistance(familyTree);

        assertThat(rd.degreeOfSeparation("Khadija", "Rami"))

                .isEqualTo(2);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Unrelated individuals")
    public void unrelatedIndividuals() {
        Map<String, List<String>> familyTree = Map.of("Priya", List.of("Rami"), "Kaito", List.of("Elif"));
        RelativeDistance rd = new RelativeDistance(familyTree);

        assertThat(rd.degreeOfSeparation("Priya", "Kaito"))

                .isEqualTo(-1);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex graph, cousins")
    public void complexGraphCousins() {
        Map<String, List<String>> familyTree = Map.ofEntries(
                        Map.entry("Aiko", List.of("Bao", "Carlos")),
                        Map.entry("Bao", List.of("Dalia", "Elias")),
                        Map.entry("Carlos", List.of("Fatima", "Gustavo")),
                        Map.entry("Dalia", List.of("Hassan", "Isla")),
                        Map.entry("Elias", List.of("Javier")),
                        Map.entry("Fatima", List.of("Khadija", "Liam")),
                        Map.entry("Gustavo", List.of("Mina")),
                        Map.entry("Hassan", List.of("Noah", "Olga")),
                        Map.entry("Isla", List.of("Pedro")),
                        Map.entry("Javier", List.of("Quynh", "Ravi")),
                        Map.entry("Khadija", List.of("Sofia")),
                        Map.entry("Liam", List.of("Tariq", "Uma")),
                        Map.entry("Mina", List.of("Viktor", "Wang")),
                        Map.entry("Noah", List.of("Xiomara")),
                        Map.entry("Olga", List.of("Yuki")),
                        Map.entry("Pedro", List.of("Zane", "Aditi")),
                        Map.entry("Quynh", List.of("Boris")),
                        Map.entry("Ravi", List.of("Celine")),
                        Map.entry("Sofia", List.of("Diego", "Elif")),
                        Map.entry("Tariq", List.of("Farah")),
                        Map.entry("Uma", List.of("Giorgio")),
                        Map.entry("Viktor", List.of("Hana", "Ian")),
                        Map.entry("Wang", List.of("Jing")),
                        Map.entry("Xiomara", List.of("Kaito")),
                        Map.entry("Yuki", List.of("Leila")),
                        Map.entry("Zane", List.of("Mateo")),
                        Map.entry("Aditi", List.of("Nia")),
                        Map.entry("Boris", List.of("Oscar")),
                        Map.entry("Celine", List.of("Priya")),
                        Map.entry("Diego", List.of("Qi")),
                        Map.entry("Elif", List.of("Rami")),
                        Map.entry("Farah", List.of("Sven")),
                        Map.entry("Giorgio", List.of("Tomoko")),
                        Map.entry("Hana", List.of("Umar")),
                        Map.entry("Ian", List.of("Vera")),
                        Map.entry("Jing", List.of("Wyatt")),
                        Map.entry("Kaito", List.of("Xia")),
                        Map.entry("Leila", List.of("Yassin")),
                        Map.entry("Mateo", List.of("Zara")),
                        Map.entry("Nia", List.of("Antonio")),
                        Map.entry("Oscar", List.of("Bianca")),
                        Map.entry("Priya", List.of("Cai")),
                        Map.entry("Qi", List.of("Dimitri")),
                        Map.entry("Rami", List.of("Ewa")),
                        Map.entry("Sven", List.of("Fabio")),
                        Map.entry("Tomoko", List.of("Gabriela")),
                        Map.entry("Umar", List.of("Helena")),
                        Map.entry("Vera", List.of("Igor")),
                        Map.entry("Wyatt", List.of("Jun")),
                        Map.entry("Xia", List.of("Kim")),
                        Map.entry("Yassin", List.of("Lucia")),
                        Map.entry("Zara", List.of("Mohammed"))
                );
        RelativeDistance rd = new RelativeDistance(familyTree);

        assertThat(rd.degreeOfSeparation("Dimitri", "Fabio"))

                .isEqualTo(9);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex graph, no shortcut, far removed nephew")
    public void complexGraphNoShortcutFarRemovedNephew() {
        Map<String, List<String>> familyTree = Map.ofEntries(
                        Map.entry("Aiko", List.of("Bao", "Carlos")),
                        Map.entry("Bao", List.of("Dalia", "Elias")),
                        Map.entry("Carlos", List.of("Fatima", "Gustavo")),
                        Map.entry("Dalia", List.of("Hassan", "Isla")),
                        Map.entry("Elias", List.of("Javier")),
                        Map.entry("Fatima", List.of("Khadija", "Liam")),
                        Map.entry("Gustavo", List.of("Mina")),
                        Map.entry("Hassan", List.of("Noah", "Olga")),
                        Map.entry("Isla", List.of("Pedro")),
                        Map.entry("Javier", List.of("Quynh", "Ravi")),
                        Map.entry("Khadija", List.of("Sofia")),
                        Map.entry("Liam", List.of("Tariq", "Uma")),
                        Map.entry("Mina", List.of("Viktor", "Wang")),
                        Map.entry("Noah", List.of("Xiomara")),
                        Map.entry("Olga", List.of("Yuki")),
                        Map.entry("Pedro", List.of("Zane", "Aditi")),
                        Map.entry("Quynh", List.of("Boris")),
                        Map.entry("Ravi", List.of("Celine")),
                        Map.entry("Sofia", List.of("Diego", "Elif")),
                        Map.entry("Tariq", List.of("Farah")),
                        Map.entry("Uma", List.of("Giorgio")),
                        Map.entry("Viktor", List.of("Hana", "Ian")),
                        Map.entry("Wang", List.of("Jing")),
                        Map.entry("Xiomara", List.of("Kaito")),
                        Map.entry("Yuki", List.of("Leila")),
                        Map.entry("Zane", List.of("Mateo")),
                        Map.entry("Aditi", List.of("Nia")),
                        Map.entry("Boris", List.of("Oscar")),
                        Map.entry("Celine", List.of("Priya")),
                        Map.entry("Diego", List.of("Qi")),
                        Map.entry("Elif", List.of("Rami")),
                        Map.entry("Farah", List.of("Sven")),
                        Map.entry("Giorgio", List.of("Tomoko")),
                        Map.entry("Hana", List.of("Umar")),
                        Map.entry("Ian", List.of("Vera")),
                        Map.entry("Jing", List.of("Wyatt")),
                        Map.entry("Kaito", List.of("Xia")),
                        Map.entry("Leila", List.of("Yassin")),
                        Map.entry("Mateo", List.of("Zara")),
                        Map.entry("Nia", List.of("Antonio")),
                        Map.entry("Oscar", List.of("Bianca")),
                        Map.entry("Priya", List.of("Cai")),
                        Map.entry("Qi", List.of("Dimitri")),
                        Map.entry("Rami", List.of("Ewa")),
                        Map.entry("Sven", List.of("Fabio")),
                        Map.entry("Tomoko", List.of("Gabriela")),
                        Map.entry("Umar", List.of("Helena")),
                        Map.entry("Vera", List.of("Igor")),
                        Map.entry("Wyatt", List.of("Jun")),
                        Map.entry("Xia", List.of("Kim")),
                        Map.entry("Yassin", List.of("Lucia")),
                        Map.entry("Zara", List.of("Mohammed"))
                );
        RelativeDistance rd = new RelativeDistance(familyTree);

        assertThat(rd.degreeOfSeparation("Lucia", "Jun"))

                .isEqualTo(14);

    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("Complex graph, some shortcuts, cross-down and cross-up, cousins "
            + "several times removed, with unrelated family tree")
    public void complexGraphSomeShortcutsCrossDownAndCrossUpCousinsSeveralTimesRe() {
        Map<String, List<String>> familyTree = Map.ofEntries(
                        Map.entry("Aiko", List.of("Bao", "Carlos")),
                        Map.entry("Bao", List.of("Dalia")),
                        Map.entry("Carlos", List.of("Fatima", "Gustavo")),
                        Map.entry("Dalia", List.of("Hassan", "Isla")),
                        Map.entry("Fatima", List.of("Khadija", "Liam")),
                        Map.entry("Gustavo", List.of("Mina")),
                        Map.entry("Hassan", List.of("Noah", "Olga")),
                        Map.entry("Isla", List.of("Pedro")),
                        Map.entry("Javier", List.of("Quynh", "Ravi")),
                        Map.entry("Khadija", List.of("Sofia")),
                        Map.entry("Liam", List.of("Tariq", "Uma")),
                        Map.entry("Mina", List.of("Viktor", "Wang")),
                        Map.entry("Noah", List.of("Xiomara")),
                        Map.entry("Olga", List.of("Yuki")),
                        Map.entry("Pedro", List.of("Zane", "Aditi")),
                        Map.entry("Quynh", List.of("Boris")),
                        Map.entry("Ravi", List.of("Celine")),
                        Map.entry("Sofia", List.of("Diego", "Elif")),
                        Map.entry("Tariq", List.of("Farah")),
                        Map.entry("Uma", List.of("Giorgio")),
                        Map.entry("Viktor", List.of("Hana", "Ian")),
                        Map.entry("Wang", List.of("Jing")),
                        Map.entry("Xiomara", List.of("Kaito")),
                        Map.entry("Yuki", List.of("Leila")),
                        Map.entry("Zane", List.of("Mateo")),
                        Map.entry("Aditi", List.of("Nia")),
                        Map.entry("Boris", List.of("Oscar")),
                        Map.entry("Celine", List.of("Priya")),
                        Map.entry("Diego", List.of("Qi")),
                        Map.entry("Elif", List.of("Rami")),
                        Map.entry("Farah", List.of("Sven")),
                        Map.entry("Giorgio", List.of("Tomoko")),
                        Map.entry("Hana", List.of("Umar")),
                        Map.entry("Ian", List.of("Vera")),
                        Map.entry("Jing", List.of("Wyatt")),
                        Map.entry("Kaito", List.of("Xia")),
                        Map.entry("Leila", List.of("Yassin")),
                        Map.entry("Mateo", List.of("Zara")),
                        Map.entry("Nia", List.of("Antonio")),
                        Map.entry("Oscar", List.of("Bianca")),
                        Map.entry("Priya", List.of("Cai")),
                        Map.entry("Qi", List.of("Dimitri")),
                        Map.entry("Rami", List.of("Ewa")),
                        Map.entry("Sven", List.of("Fabio")),
                        Map.entry("Tomoko", List.of("Gabriela")),
                        Map.entry("Umar", List.of("Helena")),
                        Map.entry("Vera", List.of("Igor")),
                        Map.entry("Wyatt", List.of("Jun")),
                        Map.entry("Xia", List.of("Kim")),
                        Map.entry("Yassin", List.of("Lucia")),
                        Map.entry("Zara", List.of("Mohammed"))
                );
        RelativeDistance rd = new RelativeDistance(familyTree);

        assertThat(rd.degreeOfSeparation("Wyatt", "Xia"))

                .isEqualTo(12);

    }

}
