import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ContainerWithMostWaterTest {
    @Test
    void containerWithMostWaterTestCase1() {
        Solution solution = new Solution();
        int[] height = {1,8,6,2,5,4,8,3,7};
        int expected = 49;

        int result = solution.maxArea(height);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void containerWithMostWaterTestCase2() {
        Solution solution = new Solution();
        int[] height = {1,1};
        int expected = 1;

        int result = solution.maxArea(height);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void containerWithMostWaterTestCase3() {
        Solution solution = new Solution();
        int[] height;
        int expected = 705634720;
        int result;
        File testcaseFile = new File("./resources/containerWithMostWaterTestCases/testcase_58.csv");

        if(!testcaseFile.exists()) {
            Assertions.fail("Testcase file does not exist.");
        }

        try(
            BufferedReader reader = Files.newBufferedReader(testcaseFile.toPath());
        ){
            String testcase = reader.readLine();
            String[] numStrs = testcase.split(",");

            height = new int[numStrs.length];

            for(int i = 0; i < numStrs.length; i++) {
                height[i] = Integer.parseInt(numStrs[i]);
            }

            result = solution.maxArea(height);

            Assertions.assertEquals(expected, result);
        }
        catch(IOException ex) {
            Assertions.fail(ex.getMessage());
        }
    }
}
