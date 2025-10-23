import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LongestCommonPrefixTest {
    @Test
    void testcase1() {
        Solution solution = new Solution();
        String[] strs = {"flower","flow","flight"};
        String expected = "fl";

        String result = solution.longestCommonPrefix(strs);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase2() {
        Solution solution = new Solution();
        String[] strs = {"dog","racecar","car"};
        String expected = "";

        String result = solution.longestCommonPrefix(strs);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase3() {
        Solution solution = new Solution();
        String[] strs = {"aa","ab"};
        String expected = "a";

        String result = solution.longestCommonPrefix(strs);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase4() {
        Solution solution = new Solution();
        String[] strs = {"acc","aaa","aaba"};
        String expected = "a";

        String result = solution.longestCommonPrefix(strs);

        Assertions.assertEquals(expected, result);
    }
}
