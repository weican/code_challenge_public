package LeetCode.Palidrome;

import org.junit.Test;

import static org.junit.Assert.*;

public class Palindrome9Test {

    @Test
    public void isPalindrome() {
        Palindrome9 palindrome9 = new Palindrome9();

        assertEquals(true, palindrome9.isPalindrome(121));
        assertEquals(true, palindrome9.isPalindrome(1221));
        assertEquals(false, palindrome9.isPalindrome(1211));
        assertEquals(false, palindrome9.isPalindrome(100));
    }
}