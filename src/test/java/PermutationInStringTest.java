import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PermutationInStringTest {
    @Test
    void testcase1() {
        Solution solution = new Solution();
        String s1 = "ab";
        String s2 = "eidbaooo";
        boolean expected = true;

        var result = solution.checkInclusion(s1, s2);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase2() {
        Solution solution = new Solution();
        String s1 = "ab";
        String s2 = "eidboaoo";
        boolean expected = false;

        var result = solution.checkInclusion(s1, s2);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase3() {
        Solution solution = new Solution();
        String s1 = "hello";
        String s2 = "ooolleoooleh";
        boolean expected = false;

        var result = solution.checkInclusion(s1, s2);

        Assertions.assertEquals(expected, result);
    }
}
