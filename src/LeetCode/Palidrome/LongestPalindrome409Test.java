package LeetCode.Palidrome;

import org.junit.Test;

import static org.junit.Assert.*;

public class LongestPalindrome409Test {

    @Test
    public void longestPalindrome() {
        LongestPalindrome409 longestPalindrome409 = new LongestPalindrome409();

        assertEquals(7, longestPalindrome409.longestPalindrome("abccccdd"));
    }
}