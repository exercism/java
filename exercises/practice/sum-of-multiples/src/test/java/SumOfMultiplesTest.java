import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SumOfMultiplesTest {

    @Test
    @DisplayName("no multiples within limit")
    public void noMultiplesWithinLimit() {
        assertThat(new SumOfMultiples(1, new int[]{3, 5}).getSum())
                .isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one factor has multiples within limit")
    public void oneFactorHasMultiplesWithinLimit() {
        assertThat(new SumOfMultiples(4, new int[]{3, 5}).getSum())
                .isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("more than one multiple within limit")
    public void moreThanOneMultipleWithinLimit() {
        assertThat(new SumOfMultiples(7, new int[]{3}).getSum())
                .isEqualTo(9);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("more than one factor with multiples within limit")
    public void moreThanOneFactorWithMultiplesWithinLimit() {
        assertThat(new SumOfMultiples(10, new int[]{3, 5}).getSum())
                .isEqualTo(23);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("each multiple is only counted once")
    public void eachMultipleIsOnlyCountedOnce() {
        assertThat(new SumOfMultiples(100, new int[]{3, 5}).getSum())
                .isEqualTo(2318);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("a much larger limit")
    public void aMuchLargerLimit() {
        assertThat(new SumOfMultiples(1000, new int[]{3, 5}).getSum())
                .isEqualTo(233168);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("three factors")
    public void threeFactors() {
        assertThat(new SumOfMultiples(20, new int[]{7, 13, 17}).getSum())
                .isEqualTo(51);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("factors not relatively prime")
    public void factorsNotRelativelyPrime() {
        assertThat(new SumOfMultiples(15, new int[]{4, 6}).getSum())
                .isEqualTo(30);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("some pairs of factors relatively prime and some not")
    public void somePairsOfFactorsRelativelyPrimeAndSomeNot() {
        assertThat(new SumOfMultiples(150, new int[]{5, 6, 8}).getSum())
                .isEqualTo(4419);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("one factor is a multiple of another")
    public void oneFactorIsAMultipleOfAnother() {
        assertThat(new SumOfMultiples(51, new int[]{5, 25}).getSum())
                .isEqualTo(275);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("much larger factors")
    public void muchLargerFactors() {
        assertThat(new SumOfMultiples(10000, new int[]{43, 47}).getSum())
                .isEqualTo(2203160);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("all numbers are multiples of 1")
    public void allNumbersAreMultiplesOf1() {
        assertThat(new SumOfMultiples(100, new int[]{1}).getSum())
                .isEqualTo(4950);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("no factors means an empty sum")
    public void noFactorsMeansAnEmptySum() {
        assertThat(new SumOfMultiples(10000, new int[]{}).getSum())
                .isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the only multiple of 0 is 0")
    public void theOnlyMultipleOf0Is0() {
        assertThat(new SumOfMultiples(1, new int[]{0}).getSum())
                .isEqualTo(0);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("the factor 0 does not affect the sum of multiples of other factors")
    public void theFactor0DoesNotAffectTheSumOfMultiplesOfOtherFactors() {
        assertThat(new SumOfMultiples(4, new int[]{3, 0}).getSum())
                .isEqualTo(3);
    }

    @Disabled("Remove to run test")
    @Test
    @DisplayName("solutions using include-exclude must extend to cardinality greater than 3")
    public void solutionsUsingIncludeExcludeMustExtendToCardinalityGreaterThan3() {
        assertThat(new SumOfMultiples(10000, new int[]{2, 3, 5, 7, 11}).getSum())
                .isEqualTo(39614537);
    }

}
