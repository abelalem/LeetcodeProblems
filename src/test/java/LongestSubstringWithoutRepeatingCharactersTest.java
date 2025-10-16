import org.abelalem.leetcode_problem.LeetcodeProblem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LongestSubstringWithoutRepeatingCharactersTest {
    @Test
    void testcase1() {
        String input = "abcabcbb";
        int expected = 3;

        int result = LeetcodeProblem.lengthOfLongestSubstring(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase2() {
        String input = "bbbbb";
        int expected = 1;

        int result = LeetcodeProblem.lengthOfLongestSubstring(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase3() {
        String input = "pwwkew";
        int expected = 3;

        int result = LeetcodeProblem.lengthOfLongestSubstring(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase4() {
        String input = "";
        int expected = 0;

        int result = LeetcodeProblem.lengthOfLongestSubstring(input);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase5() {
        String input = "abba";
        int expected = 2;

        int result = LeetcodeProblem.lengthOfLongestSubstring(input);

        Assertions.assertEquals(expected, result);
    }
}





























