package LeetCode.SlidingWindow;

import java.util.HashSet;
import java.util.Set;

public class Vowels1456 {
    /*
    Maximum Number of Vowels in a Substring of Given Length
    Given a string s and an integer k.

Return the maximum number of vowel letters in any substring of s with length k.

Vowel letters in English are (a, e, i, o, u).

Example 1:

Input: s = "abciiidef", k = 3
Output: 3
Explanation: The substring "iii" contains 3 vowel letters.
Example 2:

Input: s = "aeiou", k = 2
Output: 2
Explanation: Any substring of length 2 contains 2 vowels.
Example 3:

Input: s = "leetcode", k = 3
Output: 2
Explanation: "lee", "eet" and "ode" contain 2 vowels.
Example 4:

Input: s = "rhythms", k = 4
Output: 0
Explanation: We can see that s doesn't have any vowel letters.
Example 5:

Input: s = "tryhard", k = 4
Output: 1


Constraints:

1 <= s.length <= 10^5
s consists of lowercase English letters.
1 <= k <= s.length

     */
    public int maxVowels(String s, int k) {

        Set<Character> set = Set.of('a','e','i','o','u');
        // ANS: Sliding window
        /*
             abciiidef
             100
              001
               012
                123      <==  max=3
                 210
                   000
         */
        int count = 0, max = 0;
        for(int i = 0; i < s.length(); i++) {
            // add the contribution of the current character
            if(set.contains(s.charAt(i))) {
                count++;
            }
            // remove the contribution of the (i - k)th character which is no longer in the window
            if(i >= k && set.contains(s.charAt(i - k))) {
                count--;
            }
            max = Math.max(count, max);
        }

        return max;






//error 2 pointer time exceed
//        int max = Integer.MIN_VALUE;
//        int count;
//        for(int left = 0; left  < s.length(); left++) {
//            count = 0;
//            for(int right = left; right < k + left && k + left < s.length(); right++) {
//                if (set.contains(s.charAt(right))) {
//                    count++;
//                }
//            }
//            max = Math.max(max,count);
//        }
//
//        return max;

    }
}
