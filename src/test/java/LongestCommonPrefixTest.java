import org.abelalem.leetcode_problem.LeetcodeProblem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LongestCommonPrefixTest {
    @Test
    void testcase1() {
        String[] strs = {"flower","flow","flight"};
        String expected = "fl";

        String result = LeetcodeProblem.longestCommonPrefix(strs);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase2() {
        String[] strs = {"dog","racecar","car"};
        String expected = "";

        String result = LeetcodeProblem.longestCommonPrefix(strs);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase3() {
        String[] strs = {"aa","ab"};
        String expected = "a";

        String result = LeetcodeProblem.longestCommonPrefix(strs);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase4() {
        String[] strs = {"acc","aaa","aaba"};
        String expected = "a";

        String result = LeetcodeProblem.longestCommonPrefix(strs);

        Assertions.assertEquals(expected, result);
    }
}
