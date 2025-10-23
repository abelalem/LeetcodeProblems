
import java.util.List;

import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ThreeSumTest {

    @Test
    void threeSumTestCase1() {
        Solution solution = new Solution();
        int[] nums = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> expected = List.of(
            List.of(-1, -1, 2),
            List.of(-1, 0, 1)
        );

        List<List<Integer>> result = solution.threeSum(nums);

        Assertions.assertArrayEquals(expected.toArray(), result.toArray());
    }

    @Test
    void threeSumTestCase2() {
        Solution solution = new Solution();
        int[] nums = {0, 1, 1};
        List<List<Integer>> expected = List.of();

        List<List<Integer>> result = solution.threeSum(nums);

        Assertions.assertArrayEquals(expected.toArray(), result.toArray());
    }

    @Test
    void threeSumTestCase3() {
        Solution solution = new Solution();
        int[] nums = {0, 0, 0};
        List<List<Integer>> expected = List.of(
                List.of(0, 0, 0)
        );

        List<List<Integer>> result = solution.threeSum(nums);

        Assertions.assertArrayEquals(expected.toArray(), result.toArray());
    }

    @Test
    void threeSumTestCase4() {
        Solution solution = new Solution();
        int[] nums = {-1,0,1,2,-1,-4,-2,-3,3,0,4};
        List<List<Integer>> expected = List.of(
            List.of(-4,0,4),
            List.of(-4,1,3),
            List.of(-3,-1,4),
            List.of(-3,0,3),
            List.of(-3,1,2),
            List.of(-2,-1,3),
            List.of(-2,0,2),
            List.of(-1,-1,2),
            List.of(-1,0,1)
        );

        List<List<Integer>> result = solution.threeSum(nums);

        Assertions.assertArrayEquals(expected.toArray(), result.toArray());
    }

    @Test
    void threeSumTestCase5() {
        Solution solution = new Solution();
        int[] nums = {0,0,0,0};
        List<List<Integer>> expected = List.of(
            List.of(0, 0, 0)
        );

        List<List<Integer>> result = solution.threeSum(nums);

        Assertions.assertArrayEquals(expected.toArray(), result.toArray());
    }

    @Test
    void threeSumTestCase6() {
        Solution solution = new Solution();
        int[] nums = {2,-3,0,-2,-5,-5,-4,1,2,-2,2,0,2,-4,5,5,-10};
        List<List<Integer>> expected = List.of(
            List.of(-10,5,5),
            List.of(-5,0,5),
            List.of(-4,2,2),
            List.of(-3,-2,5),
            List.of(-3,1,2),
            List.of(-2,0,2)
        );

        List<List<Integer>> result = solution.threeSum(nums);

        Assertions.assertArrayEquals(expected.toArray(), result.toArray());
    }
}
