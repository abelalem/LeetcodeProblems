import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LongestSubstringWithoutRepeatingCharactersTest {
    @Test
    void testcase1() {
        Solution solution = new Solution();
        String input = "abcabcbb";
        int expected = 3;

        int result = solution.lengthOfLongestSubstring(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase2() {
        Solution solution = new Solution();
        String input = "bbbbb";
        int expected = 1;

        int result = solution.lengthOfLongestSubstring(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase3() {
        Solution solution = new Solution();
        String input = "pwwkew";
        int expected = 3;

        int result = solution.lengthOfLongestSubstring(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase4() {
        Solution solution = new Solution();
        String input = "";
        int expected = 0;

        int result = solution.lengthOfLongestSubstring(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase5() {
        Solution solution = new Solution();
        String input = "abba";
        int expected = 2;

        int result = solution.lengthOfLongestSubstring(input);

        Assertions.assertEquals(expected, result);
    }
}





























