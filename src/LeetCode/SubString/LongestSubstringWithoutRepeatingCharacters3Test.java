package LeetCode.SubString;

import LeetCode.Palidrome.LongestPalindrome409;
import org.junit.Test;

import static org.junit.Assert.*;

public class LongestSubstringWithoutRepeatingCharacters3Test {


    @Test
    public void lengthOfLongestSubstring() {
        LongestSubstringWithoutRepeatingCharacters3 longestSubstringWithoutRepeatingCharacters3 =
                new LongestSubstringWithoutRepeatingCharacters3();

       assertEquals(3, longestSubstringWithoutRepeatingCharacters3.lengthOfLongestSubstring("abcabcbb"));
    }
}