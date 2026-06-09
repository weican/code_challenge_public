package LeetCode.SubString;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters3 {
    /*
Given a string, find the length of the longest substring without repeating characters.

Example 1:

Input: "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3.
Example 2:

Input: "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.
Example 3:

Input: "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
 Note that the answer must be a substring, "pwke" is a subsequence and not a substring.


 Ans: Sliding window + HashSet, 題目是說找出最長無重複的數，所以可以用set 紀錄最大數量


The naive approach is very straightforward. But it is too slow. So how can we optimize it?
In the naive approaches, we repeatedly check a substring to see if it has duplicate character. But it is unnecessary. If a substring s_{ij}s
ij from index ii to j - 1j−1 is already checked to have no duplicate characters. We only need to check if s[j]s[j] is already in the substring s_{ij}s
ij
​
To check if a character is already in the substring, we can scan the substring, which leads to an O(n^2)O(n2) algorithm. But we can do better.

By using HashSet as a sliding window, checking if a character in the current can be done in O(1)O(1).

A sliding window is an abstract concept commonly used in array/string problems. A window is a range of elements in the array/string
which usually defined by the start and end indices, i.e. [i, j)[i,j) (left-closed, right-open). A sliding window is a window "slides"
its two boundaries to the certain direction. For example, if we slide [i, j)[i,j) to the right by 11 element, then it becomes [i+1, j+1)[i+1,j+1) (left-closed, right-open).

Back to our problem. We use HashSet to store the characters in current window [i, j)[i,j) (j = ij=i initially).
Then we slide the index jj to the right. If it is not in the HashSet, we slide jj further. Doing so until s[j] is already in the HashSet.
At this point, we found the maximum size of substrings without duplicate characters start with index ii. If we do this for all ii, we get our answer.
     */
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int ans = 0, right = 0, left = 0;
        int len = s.length();

        while(right < len && left < len) {
            // try to extend the range [left, right]
            if(!set.contains(s.charAt(right))) {
                set.add(s.charAt(right++));
                ans = Math.max(ans, right - left);  //keep max range
            } else {
                set.remove(s.charAt(left++));
            }
        }

        return ans;

    }

    /*
滑动窗口
left左，i是右，index数组长为256，记录每个字符最新出现的下标，初始化为-1
遍历string
    比较当前字符s.charAt(i)在index里的最新位置和left左边界谁大，大的那个成为新的边界，因为不能有重复
    然后更新index的s.charAt(i)位置
    然后算距离，和res比谁小
*/

        public int lengthOfLongestSubstring2(String s) {

            int[] index = new int[256];

            Arrays.fill(index, -1);

            int maxLen = 0, left = 0;

            for (int i = 0; i < s.length(); i++) {
                char curChar = s.charAt(i);
                //更新左边界，要么还是原来的左边界，要么是i指向的当前字符在index[]中的最新位置
                left = Math.max(left, index[curChar] + 1);
                index[curChar] = i;
                maxLen = Math.max(maxLen, i - left + 1);
            }
            return maxLen;
        }
}
