import org.abelalem.leetcode_problem.LeetcodeProblem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ValidPalindromeTest {
    @Test
    void shouldReturn_True_ValidPalindrome() {
        boolean expected = true;
        String str = "A man, a plan, a canal: Panama";

        boolean result = LeetcodeProblem.isPalindrome(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void shouldReturn_False_ValidPalindrom() {
        boolean expected = false;
        String str = "race a car";

        boolean result = LeetcodeProblem.isPalindrome(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void shouldReturn_True_ForEmptyString() {
        boolean expected = true;
        String str = " ";

        boolean result = LeetcodeProblem.isPalindrome(str);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void shouldReturn_False_ForStringContainingNumber() {
        boolean expected = false;
        String str = "0P";

        boolean result = LeetcodeProblem.isPalindrome(str);

        Assertions.assertEquals(expected, result);
    }
}
