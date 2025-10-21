import org.abelalem.leetcode_problem.LeetcodeProblem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RemoveElementTest {

    @Test
    void testcase1() {
        int[] nums = {3,2,2,3};
        int val = 3;
        int[] expected = {2, 2};

        int result = LeetcodeProblem.removeElement(nums, val);

        Assertions.assertEquals(expected.length, result);

        for(int i = 0; i < result; i++) {
            Assertions.assertEquals(expected[i], nums[i]);
        }
    }

    @Test
    void testcase2() {
        int[] nums = {0,1,2,2,3,0,4,2};
        int val = 2;
        int[] expected = {0, 1, 3, 0, 4};

        int result = LeetcodeProblem.removeElement(nums, val);

        Assertions.assertEquals(expected.length, result);

        for(int i = 0; i < result; i++) {
            Assertions.assertEquals(expected[i], nums[i]);
        }
    }
}
