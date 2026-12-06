import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class KindergartenGardenTest {

    @Test
    @DisplayName("partial garden -> garden with single student")
    public void partialGardenGardenWithSingleStudent() {
        assertThat(new KindergartenGarden("RC\nGG")
                .getPlantsOfStudent("Alice"))
                .containsExactly(
                        Plant.RADISHES,
                        Plant.CLOVER,
                        Plant.GRASS,
                        Plant.GRASS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("partial garden -> different garden with single student")
    public void partialGardenDifferentGardenWithSingleStudent() {
        assertThat(new KindergartenGarden("VC\nRC")
                .getPlantsOfStudent("Alice"))
                .containsExactly(
                        Plant.VIOLETS,
                        Plant.CLOVER,
                        Plant.RADISHES,
                        Plant.CLOVER);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("partial garden -> garden with two students")
    public void partialGardenGardenWithTwoStudents() {
        assertThat(new KindergartenGarden("VVCG\nVVRC")
                .getPlantsOfStudent("Bob"))
                .containsExactly(
                        Plant.CLOVER,
                        Plant.GRASS,
                        Plant.RADISHES,
                        Plant.CLOVER);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("partial garden -> multiple students for the same garden with three "
            + "students -> second student's garden")
    public void partialGardenMultipleStudentsForTheSameGardenWithThreeStudentsSec() {
        assertThat(new KindergartenGarden("VVCCGG\nVVCCGG")
                .getPlantsOfStudent("Bob"))
                .containsExactly(
                        Plant.CLOVER,
                        Plant.CLOVER,
                        Plant.CLOVER,
                        Plant.CLOVER);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("partial garden -> multiple students for the same garden with three "
            + "students -> third student's garden")
    public void partialGardenMultipleStudentsForTheSameGardenWithThreeStudentsThi() {
        assertThat(new KindergartenGarden("VVCCGG\nVVCCGG")
                .getPlantsOfStudent("Charlie"))
                .containsExactly(Plant.GRASS, Plant.GRASS, Plant.GRASS, Plant.GRASS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Alice, first student's garden")
    public void fullGardenForAliceFirstStudentSGarden() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Alice"))
                .containsExactly(
                        Plant.VIOLETS,
                        Plant.RADISHES,
                        Plant.VIOLETS,
                        Plant.RADISHES);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Bob, second student's garden")
    public void fullGardenForBobSecondStudentSGarden() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Bob"))
                .containsExactly(
                        Plant.CLOVER,
                        Plant.GRASS,
                        Plant.CLOVER,
                        Plant.CLOVER);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Charlie")
    public void fullGardenForCharlie() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Charlie"))
                .containsExactly(
                        Plant.VIOLETS,
                        Plant.VIOLETS,
                        Plant.CLOVER,
                        Plant.GRASS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for David")
    public void fullGardenForDavid() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("David"))
                .containsExactly(
                        Plant.RADISHES,
                        Plant.VIOLETS,
                        Plant.CLOVER,
                        Plant.RADISHES);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Eve")
    public void fullGardenForEve() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Eve"))
                .containsExactly(
                        Plant.CLOVER,
                        Plant.GRASS,
                        Plant.RADISHES,
                        Plant.GRASS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Fred")
    public void fullGardenForFred() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Fred"))
                .containsExactly(
                        Plant.GRASS,
                        Plant.CLOVER,
                        Plant.VIOLETS,
                        Plant.CLOVER);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Ginny")
    public void fullGardenForGinny() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Ginny"))
                .containsExactly(
                        Plant.CLOVER,
                        Plant.GRASS,
                        Plant.GRASS,
                        Plant.CLOVER);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Harriet")
    public void fullGardenForHarriet() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Harriet"))
                .containsExactly(
                        Plant.VIOLETS,
                        Plant.RADISHES,
                        Plant.RADISHES,
                        Plant.VIOLETS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Ileana")
    public void fullGardenForIleana() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Ileana"))
                .containsExactly(
                        Plant.GRASS,
                        Plant.CLOVER,
                        Plant.VIOLETS,
                        Plant.CLOVER);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Joseph")
    public void fullGardenForJoseph() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Joseph"))
                .containsExactly(
                        Plant.VIOLETS,
                        Plant.CLOVER,
                        Plant.VIOLETS,
                        Plant.GRASS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Kincaid, second to last student's garden")
    public void fullGardenForKincaidSecondToLastStudentSGarden() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Kincaid"))
                .containsExactly(
                        Plant.GRASS,
                        Plant.CLOVER,
                        Plant.CLOVER,
                        Plant.GRASS);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("full garden -> for Larry, last student's garden")
    public void fullGardenForLarryLastStudentSGarden() {
        assertThat(new KindergartenGarden("VRCGVVRVCGGCCGVRGCVCGCGV\nVRCCCGCRRGVCGCRVVCVGCGCV")
                .getPlantsOfStudent("Larry"))
                .containsExactly(
                        Plant.GRASS,
                        Plant.VIOLETS,
                        Plant.CLOVER,
                        Plant.VIOLETS);
    }

}
