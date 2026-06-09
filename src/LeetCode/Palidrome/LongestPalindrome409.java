package LeetCode.Palidrome;

import java.util.HashSet;
import java.util.Set;

public class LongestPalindrome409 {
    /*
    Given a string which consists of lowercase or uppercase letters,
    find the length of the longest palindromes that can be built with those letters.

This is case sensitive, for example "Aa" is not considered a palindrome here.

Note:
Assume the length of given string will not exceed 1,010.

Example:

Input:
"abccccdd"

Output:
7

Explanation:
One longest palindrome that can be built is "dccaccd", whose length is 7.


Ans:
    HashSet stores these number and if char is contained in set, count++
     */
    public int longestPalindrome(String s) {

        Set<Character> set = new HashSet<>();
        int count = 0;
        for(int i = 0; i < s.length(); i++) {
            if(set.contains(s.charAt(i))) {
                set.remove(s.charAt(i));
                count++;    // a half of chars is counted
            } else  set.add(s.charAt(i));
        }
        return set.isEmpty() ? count*2 : count*2 + 1;
    }
}
