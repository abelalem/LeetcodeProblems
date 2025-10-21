import org.abelalem.leetcode_problem.LeetcodeProblem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ConcatenationOfArrayTest {
    @Test
    void testcase1() {
        int[] nums = {1,2,1};
        int[] expected = {1,2,1,1,2,1};

        int[] result = LeetcodeProblem.getConcatenation(nums);

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void testcase2() {
        int[] nums = {1,3,2,1};
        int[] expected = {1,3,2,1,1,3,2,1};

        int[] result = LeetcodeProblem.getConcatenation(nums);

        Assertions.assertArrayEquals(expected, result);
    }
}
