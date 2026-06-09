package LeetCode.Palidrome;

import java.util.HashSet;
import java.util.Set;

public class PalindromePermutation266 {
    /*


Given a string, determine if a permutation of the string could form a palindrome.

Example 1:

Input: "code"
Output: false
Example 2:

Input: "aab"
Output: true
Example 3:

Input: "carerac"
Output: true
Hint:

Consider the palindromes of odd vs even length. What difference do you notice?
Count the frequency of each character.
If each character occurs even number of times, then it must be a palindrome. How about character which occurs odd number of times?


ANS:  有一個字串，問重新排列後有沒有可能做成 Palindrome
我們可以用set or bucket sort 的概念去處理。
已經存在則set remove, vice versa
最後set > 2 則 false



     */
    public boolean canPermutePalindrome(String s) {
        Set<Character> set = new HashSet<>();

        for(int i = 0; i < s.length(); i++) {
            if(!set.contains(s.charAt(i))) {
                set.add(s.charAt(i));
            } else {
                set.remove(s.charAt(i));
            }
        }

        return set.size() < 2;
    }
}
