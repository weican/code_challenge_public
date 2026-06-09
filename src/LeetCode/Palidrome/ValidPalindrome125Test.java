package LeetCode.Palidrome;

import org.junit.Test;

import static org.junit.Assert.*;

public class ValidPalindrome125Test {

    @Test
    public void isPalindrome() {
        ValidPalindrome125 validPalindrome125 = new ValidPalindrome125();

         assertEquals(true, validPalindrome125.isPalindrome("A man, a plan, a canal: Panama"));
         assertEquals(true, validPalindrome125.isPalindrome(""));
         assertEquals(false, validPalindrome125.isPalindrome("race a car"));
    }
}