import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LongestConsecutiveSequenceTest {

    @Test
    void shouldReturn_2_LongestConsecutive() {
        Solution solution = new Solution();
        int[] nums;
        int expected = 2;
        int longest;
        File testcaseFile = new File("./resources/longestConsecutiveSequenceTestCases/testcase_73.csv");

        if(!testcaseFile.exists()) {
            Assertions.fail("Testcase file does not exist.");
        }

        try(
            BufferedReader reader = Files.newBufferedReader(testcaseFile.toPath());
        ){
            String testcase = reader.readLine();
            String[] numStrs = testcase.split(",");

            nums = new int[numStrs.length];

            for(int i = 0; i < numStrs.length; i++) {
                nums[i] = Integer.parseInt(numStrs[i], 10);
            }

            longest = solution.longestConsecutive(nums);

            Assertions.assertEquals(expected, longest);
        }
        catch(IOException ex) {
            Assertions.fail(ex.getMessage());
        }
    }

    @Test
    void shouldReturn_3_LongestConsecutive() {
        Solution solution = new Solution();
        int expected = 3;
        int[] nums = {3, 1, 2};

        int longest = solution.longestConsecutive(nums);

        Assertions.assertEquals(expected, longest);

        nums = new int[]{1,0,1,2};

        longest = solution.longestConsecutive(nums);

        Assertions.assertEquals(expected, longest);

        nums = new int[]{1,2,0,1};

        longest = solution.longestConsecutive(nums);

        Assertions.assertEquals(expected, longest);

        nums = new int[]{-1,-9,-5,-2,-9,8,-8,1,-9,-3,-3};

        longest = solution.longestConsecutive(nums);

        Assertions.assertEquals(expected, longest);
    }

    @Test
    void shouldReturn_4_LongestConsecutive() {
        Solution solution = new Solution();
        int[] nums = {100, 4, 200, 1, 3, 2};
        int expected = 4;

        int longest = solution.longestConsecutive(nums);

        Assertions.assertEquals(expected, longest);
    }

    @Test
    void shouldReturn_7_LongestConsecutive() {
        Solution solution = new Solution();
        int[] nums = {-5,-5,-4,8,3,1,-4,-6,-7,4,8,-1,8,-3,-8,-9,-7,-3,2,-8,5,-1,3,-8,-6};
        int expected = 7;

        int longest = solution.longestConsecutive(nums);

        Assertions.assertEquals(expected, longest);
    }

    @Test
    void shouldReturn_8_LongestConsecutive() {
        Solution solution = new Solution();
        int[] nums = {4,2,2,-4,0,-2,4,-3,-4,-4,-5,1,4,-9,5,0,6,-8,-1,-3,6,5,-8,-1,-5,-1,2,-9,1};
        int expected = 8;
        int longest = solution.longestConsecutive(nums);

        Assertions.assertEquals(expected, longest);
    }

    @Test
    void shouldReturn_9_LongestConsecutive() {
        Solution solution = new Solution();
        int[] nums = {0,3,7,2,5,8,4,6,0,1};

        int longest = solution.longestConsecutive(nums);

        Assertions.assertEquals(9, longest);
    }

    @Test
    void shouldReturn_290_LongestConsecutive() {
        Solution solution = new Solution();
        int[] nums;
        int expected = 290;
        int longest;
        File testcaseFile = new File("./resources/longestConsecutiveSequenceTestCases/testcase_74.csv");

        if(!testcaseFile.exists()) {
            Assertions.fail("Testcase file does not exist.");
        }

        try(
            BufferedReader reader = Files.newBufferedReader(testcaseFile.toPath());
        ){
            String testcase = reader.readLine();
            String[] numStrs = testcase.split(",");

            nums = new int[numStrs.length];

            for(int i = 0; i < numStrs.length; i++) {
                nums[i] = Integer.parseInt(numStrs[i]);
            }

            longest = solution.longestConsecutive(nums);

            Assertions.assertEquals(expected, longest);
        }
        catch(IOException ex) {
            Assertions.fail(ex.getMessage());
        }
    }
}
