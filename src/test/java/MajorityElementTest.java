import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MajorityElementTest {
    @Test
    void testcase1() {
        Solution solution = new Solution();
        int[] nums = {3,2,3};
        int expected = 3;

        int result = solution.majorityElement(nums);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void testcase2() {
        Solution solution = new Solution();
        int[] nums = {2,2,1,1,1,2,2};
        int expected = 2;

        int result = solution.majorityElement(nums);

        Assertions.assertEquals(expected, result);
    }
}
