import org.abelalem.leetcode_problem.LeetcodeProblem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PermutationInStringTest {
    @Test
    void testcase1() {
        String s1 = "ab";
        String s2 = "eidbaooo";
        boolean expected = true;

        var result = LeetcodeProblem.checkInclusion(s1, s2);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase2() {
        String s1 = "ab";
        String s2 = "eidboaoo";
        boolean expected = false;

        var result = LeetcodeProblem.checkInclusion(s1, s2);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase3() {
        String s1 = "hello";
        String s2 = "ooolleoooleh";
        boolean expected = false;

        var result = LeetcodeProblem.checkInclusion(s1, s2);

        Assertions.assertEquals(expected, result);
    }
}
