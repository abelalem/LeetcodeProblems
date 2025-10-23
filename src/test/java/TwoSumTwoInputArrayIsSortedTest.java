import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TwoSumTwoInputArrayIsSortedTest {
    @Test
    void twoSumTestCase1() {
        Solution solution = new Solution();
        int[] numbers = {2,7,11,15};
        int target = 9;
        int[] expected = {1, 2};

        int[] result = solution.twoSum(numbers, target);

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void twoSumTestCase2() {
        Solution solution = new Solution();
        int[] numbers = {2,3,4};
        int target = 6;
        int[] expected = {1, 3};

        int[] result = solution.twoSum(numbers, target);

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void twoSumTestCase3() {
        Solution solution = new Solution();
        int[] numbers = {-1,0};
        int target = -1;
        int[] expected = {1, 2};

        int[] result = solution.twoSum(numbers, target);

        Assertions.assertArrayEquals(expected, result);
    }
}
