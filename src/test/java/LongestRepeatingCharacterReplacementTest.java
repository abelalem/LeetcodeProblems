import org.abelalem.leetcode_problem.LeetcodeProblem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LongestRepeatingCharacterReplacementTest {
    @Test
    void testcase1() {
        String input = "ABAB";
        int k = 2;
        int expected = 4;

        int result = LeetcodeProblem.characterReplacement(input, k);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase2() {
        String input = "AABABBA";
        int k = 1;
        int expected = 4;

        int result = LeetcodeProblem.characterReplacement(input, k);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase3() {
        String input = "BAAAB";
        int k = 2;
        int expected = 5;

        int result = LeetcodeProblem.characterReplacement(input, k);

        Assertions.assertEquals(expected, result);
    }
}
