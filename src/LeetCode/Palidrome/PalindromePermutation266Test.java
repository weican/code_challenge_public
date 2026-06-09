package LeetCode.Palidrome;

import org.junit.Test;

import static org.junit.Assert.*;

public class PalindromePermutation266Test {

    @Test
    public void canPermutePalindrome() {
        PalindromePermutation266 palindromePermutation266 = new PalindromePermutation266();

        assertEquals(true, palindromePermutation266.canPermutePalindrome("aab"));
        assertEquals(false, palindromePermutation266.canPermutePalindrome("code"));
        assertEquals(true, palindromePermutation266.canPermutePalindrome("carerac"));
        assertEquals(true, palindromePermutation266.canPermutePalindrome("careracdd"));
        assertEquals(true, palindromePermutation266.canPermutePalindrome("careracdde"));
        assertEquals(false, palindromePermutation266.canPermutePalindrome("apple"));
    }
}