package LeetCode.Palidrome;

import org.junit.Test;

import static org.junit.Assert.*;

public class ValidPalindromeII680Test {

    @Test
    public void validPalindrome() {
        ValidPalindromeII680 validPalindromeII680 = new ValidPalindromeII680();

        assertEquals(true, validPalindromeII680.validPalindrome("aba"));
        assertEquals(true, validPalindromeII680.validPalindrome("abaa"));
        assertEquals(false, validPalindromeII680.validPalindrome("abaag"));
    }
}