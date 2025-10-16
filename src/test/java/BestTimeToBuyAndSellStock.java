import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.abelalem.leetcode_problem.LeetcodeProblem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BestTimeToBuyAndSellStock {
    @Test
    void bestTimeToBuyAndSellStockTestCase1() {
        int[] prices = {7,1,5,3,6,4};
        int expected = 5;

        int result = LeetcodeProblem.maxProfit(prices);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void bestTimeToBuyAndSellStockTestCase2() {
        int[] prices = {7,6,4,3,1};
        int expected = 0;

        int result = LeetcodeProblem.maxProfit(prices);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void bestTimeToBuyAndSellStockTestCase3() {
        int[] prices = {2,4,1};
        int expected = 2;

        int result = LeetcodeProblem.maxProfit(prices);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void bestTimeToBuyAndSellStockTestCase4() {
        int[] prices = {2,4,1,11,7};
        int expected = 10;

        int result = LeetcodeProblem.maxProfit(prices);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void bestTimeToBuyAndSellStockTestCase5() {
        int[] prices = {7,1,5,3,6,4,7};
        int expected = 6;

        int result = LeetcodeProblem.maxProfit(prices);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void bestTimeToBuyAndSellStockTestCase6() {
        int[] prices = {2,1,2,1,0,1,2};
        int expected = 2;

        int result = LeetcodeProblem.maxProfit(prices);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void bestTimeToBuyAndSellStockTestCase7() {
        int[] prices = {3,3,5,0,0,3,1,4};
        int expected = 4;

        int result = LeetcodeProblem.maxProfit(prices);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void bestTimeToBuyAndSellStockTestCase8() {
        int[] prices;
        int expected = 999;
        int result;
        File testcaseFile = new File("./resources/bestTimeToBuyAndSellStockTestCases/testcase_203.csv");

        if(!testcaseFile.exists()) {
            Assertions.fail("Testcase file does not exist.");
        }

        try(
            BufferedReader reader = Files.newBufferedReader(testcaseFile.toPath());
        ){
            String testcase = reader.readLine();
            String[] priceStrs = testcase.split(",");

            prices = new int[priceStrs.length];

            for(int i = 0; i < prices.length; i++) {
                prices[i] = Integer.parseInt(priceStrs[i]);
            }

            result = LeetcodeProblem.maxProfit(prices);

            Assertions.assertEquals(expected, result);
        }
        catch(IOException ex) {
            Assertions.fail(ex.getMessage());
        }
    }

    @Test
    void bestTimeToBuyAndSellStockTestCase9() {
        int[] prices = {2, 6, 1, 4, 3};
        int expected = 4;

        int result = LeetcodeProblem.maxProfit(prices);

        Assertions.assertEquals(expected, result);
    }
}
