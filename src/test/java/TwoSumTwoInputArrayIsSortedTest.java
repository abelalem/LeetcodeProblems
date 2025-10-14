import org.abelalem.leetcode_problem.LeetcodeProblem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TwoSumTwoInputArrayIsSortedTest {
    @Test
    void twoSumTestCase1() {
        int[] numbers = {2,7,11,15};
        int target = 9;
        int[] expected = {1, 2};

        int[] result = LeetcodeProblem.twoSum(numbers, target);

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void twoSumTestCase2() {
        int[] numbers = {2,3,4};
        int target = 6;
        int[] expected = {1, 3};

        int[] result = LeetcodeProblem.twoSum(numbers, target);

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void twoSumTestCase3() {
        int[] numbers = {-1,0};
        int target = -1;
        int[] expected = {1, 2};

        int[] result = LeetcodeProblem.twoSum(numbers, target);

        Assertions.assertArrayEquals(expected, result);
    }
}
