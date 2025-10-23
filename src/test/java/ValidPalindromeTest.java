import org.abelalem.leetcode_problem.Solution;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ValidPalindromeTest {
    @Test
    void shouldReturn_True_ValidPalindrome() {
        Solution solution = new Solution();
        boolean expected = true;
        String str = "A man, a plan, a canal: Panama";

        boolean result = solution.isPalindrome(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void shouldReturn_False_ValidPalindrom() {
        Solution solution = new Solution();
        boolean expected = false;
        String str = "race a car";

        boolean result = solution.isPalindrome(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void shouldReturn_True_ForEmptyString() {
        Solution solution = new Solution();
        boolean expected = true;
        String str = " ";

        boolean result = solution.isPalindrome(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void shouldReturn_False_ForStringContainingNumber() {
        Solution solution = new Solution();
        boolean expected = false;
        String str = "0P";

        boolean result = solution.isPalindrome(str);

        Assertions.assertEquals(expected, result);
    }
}
