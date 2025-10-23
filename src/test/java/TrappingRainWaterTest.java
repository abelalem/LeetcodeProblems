import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TrappingRainWaterTest {
    @Test
    void trappingRainWaterTestCase1() {
        Solution solution = new Solution();
        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};
        int expected = 6;

        int result = solution.trap(height);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void trappingRainWaterTestCase2() {
        Solution solution = new Solution();
        int[] height = {4,2,0,3,2,5};
        int expected = 9;

        int result = solution.trap(height);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void trappingRainWaterTestCase3() {
        Solution solution = new Solution();
        int[] height = {4,2,3};
        int expected = 1;

        int result = solution.trap(height);

        Assertions.assertEquals(expected, result);
    }
}
