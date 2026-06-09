package LeetCode.SubString;

import java.lang.reflect.Array;
import java.util.Arrays;

public class PermutationInString567 {
    /*
    Given two strings s1 and s2, write a function to return true if s2 contains the permutation of s1.
    In other words, one of the first string's permutations is the substring of the second string.

Example 1:

Input: s1 = "ab" s2 = "eidbaooo"
Output: True
Explanation: s2 contains one permutation of s1 ("ba").
Example 2:

Input:s1= "ab" s2 = "eidboaoo"
Output: False

Note:

The input strings only contain lower case letters.
The length of both given strings is in range [1, 10,000].

不需要找到s1的全排列，因为我们只需要考虑s2中是否包含s1中同样个数的字符，并且这些字符是连在一起的就行了。因此，我们可以使用一个滑动窗口，
在s2上滑动。在这个滑动窗口中的字符及其个数是否刚好等于s1中的字符及其个数，此外滑动窗口保证了这些字符是连在一起的。
     */

    public boolean checkInclusion(String s1, String s2) {
        if(s1.length() > s2.length()) return false;

        int[] hash1 = new int[26];
        int[] hash2 = new int[26];
        // Iterator 0 to s1.length
        for(int i = 0; i < s1.length(); i++) {
            hash1[s1.charAt(i) - 'a']++;
            hash2[s2.charAt(i) - 'a']++;
        }

        if(Arrays.equals(hash1, hash2) )
                return true;

        //Two pointer sliding window
        int start = 0;
        int end = s1.length();

        while (end < s2.length()) {
            if(hash2[s2.charAt(start) - 'a'] > 0) {
                hash2[s2.charAt(start) - 'a']--;
            }
            hash2[s2.charAt(end) - 'a']++;
            if(Arrays.equals(hash1,hash2)) {
                return  true;
            }
            end++;
            start++;

        }

        return false;
    }

    public boolean checkInclusion2(String permutation , String str) {
        if (permutation .length() > str.length()) {
            return false;
        }
        int[] count = new int[26];

        //分成兩段，第一段只確認到s1長度， permutation的string ++, Str--
        for (int i = 0; i < permutation.length(); i++) {
            count[permutation.charAt(i) - 'a']++;
            count[str.charAt(i) - 'a']--;
        }
        //         a,b,c,d, e,f,g,h,i
        //count = [1,1,0,0,-1,0,0,0,-1, ....]
        if (allZero(count)) {
            return true;
        }
        // 確認s2 - s1 之間的數
        for (int i = permutation.length(); i < str.length(); i++) {
            count[str.charAt(i) - 'a']--;   //只要是str 都減去
            count[str.charAt(i - permutation .length()) - 'a']++;  //permutation 之後的都++
            if (allZero(count)) {
                return true;
            }
        }

        return false;
    }

    private boolean allZero(int[] count) {
        for (int i = 0; i < count.length; i++) {
            if (count[i] != 0) {
                return false;
            }
        }
        return true;
    }
}
