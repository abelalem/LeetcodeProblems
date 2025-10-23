import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LongestRepeatingCharacterReplacementTest {
    @Test
    void testcase1() {
        Solution solution = new Solution();
        String input = "ABAB";
        int k = 2;
        int expected = 4;

        int result = solution.characterReplacement(input, k);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase2() {
        Solution solution = new Solution();
        String input = "AABABBA";
        int k = 1;
        int expected = 4;

        int result = solution.characterReplacement(input, k);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase3() {
        Solution solution = new Solution();
        String input = "BAAAB";
        int k = 2;
        int expected = 5;

        int result = solution.characterReplacement(input, k);

        Assertions.assertEquals(expected, result);
    }
}
