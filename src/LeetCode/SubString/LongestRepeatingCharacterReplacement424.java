package LeetCode.SubString;

public class LongestRepeatingCharacterReplacement424 {
        /*
        Given a string s that consists of only uppercase English letters, you can perform at most k operations on that string.

        In one operation, you can choose any character of the string and change it to any other uppercase English character.

        Find the length of the longest sub-string containing all repeating letters you can get after performing the above operations.

        Note:
        Both the string's length and k will not exceed 104.

        Example 1:

        Input:
        s = "ABAB", k = 2

        Output:
        4

        Explanation:
        Replace the two 'A's with two 'B's or vice versa.


        Example 2:

        Input:
        s = "AABABBA", k = 1

        Output:
        4

        Explanation:
        Replace the one 'A' in the middle with 'B' and form "AABBBBA".
        The substring "BBBB" has the longest repeating letters, which is 4.

题目的意思比较清楚，不过可能的情况有很多，不可能用代码去寻找最佳的替换位置，所以这里采用一种滑动窗口的方法。
定义start和end两个标记，中间的内容即是窗口，计算窗口内所有字母出现的次数，因为全是大写字母，所以可以用一个26位的数组来记录窗口内每个字母出现的次数。
找到窗口内出现最多的次数，加上允许替换的字母数k，看是否超过窗口宽度，如果超过了，说明窗口还可以更长， 也就是说窗口内重复的字母的长度可以更长，
就将end右移一位，形成新的窗口，然后继续重复上面的步骤。如果没超过，说明能构成的最长的重复字母长度已经到顶了，这时应该将start右移一位，来寻找新的可能的更长重复字母长度。
每次计算重复字母长度时，当出现更长的可能时，都更新最终的结果。
为了减少时间复杂度，我们不去每次都遍历窗口来计算出现的字母次数，而是在移动end或者start时，将对应位置的字母的次数加一或者减一。
要注意各种边界条件是什么。

作者：Cloudox_
链接：https://www.jianshu.com/p/1dd6540cc99f
来源：简书
简书著作权归作者所有，任何形式的转载都请联系作者获得授权并注明出处。

         */

    public int characterReplacement2(String s, int k) {
        if (s.length() < 1) return 0;

        int start = 0;
        int end = 0;
        int res = 0;
        int[] charNum = new int[26];
        charNum[s.charAt(0) - 'A']++;
        while (s.length() > end) {
            int maxChar = 0;
            for (int i = 0; i < 26; i++) {
                if (charNum[i] > maxChar) maxChar = charNum[i];
            }

            if (maxChar + k > end - start) {
                end++;
                if (end < s.length()) charNum[s.charAt(end) - 'A']++;
            } else {
                charNum[s.charAt(start) - 'A']--;
                start++;
            }

            if (maxChar + k > res)
                res = maxChar + k <= s.length() ? maxChar + k : s.length();
        }
        return res;
    }

    public int characterReplacement(String s, int k) {
        int[] charCount = new int[26];
        int left = 0, right = 0, maxLen = 0, maxCount = 0;

        while( right < s.length()) {
            charCount[s.charAt(right) - 'A']++;
            maxCount = Math.max(maxCount, charCount[s.charAt(right) - 'A']);  //目前有多少連續的字母
            if((right - left + 1 - maxCount) > k) {    // range - maxCount > 可替換的次數, 窗口内重复的字母的长度可以更长
                charCount[s.charAt(left) - 'A']--;
                left++;
            }
            right++;
        }

        return right - left;

    }
}
