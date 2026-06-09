package LeetCode.ArrayAndString;

public class IsSubsequence392 {
    /*
    Given a string s and a string t, check if s is subsequence of t.

You may assume that there is only lower case English letters in both s and t. t is potentially a very long (length ~= 500,000) string,
 and s is a short string (<=100).

A subsequence of a string is a new string which is formed from the original string by deleting some (can be none)
of the characters without disturbing the relative positions of the remaining characters. (ie, "ace" is a subsequence of "abcde" while "aec" is not).

Example 1:
s = "abc", t = "ahbgdc"

Return true.

Example 2:
s = "axc", t = "ahbgdc"

Return false.

Follow up:
If there are lots of incoming S, say S1, S2, ... , Sk where k >= 1B, and you want to check one by one to see if T has its subsequence. In this scenario, how would you change your code?

Credits:
Special thanks to @pbrother for adding this problem and creating all test cases.

Ans: 我们可以用两个指针分别指向字符串s和t，然后如果字符相等，则i和j自增1，反之只有j自增1，最后看i是否等于s的长度，等于说明s已经遍历完了，
而且字符都有在t中出现过，参见代码如下：
     */
    public boolean isSubsequence(String s, String t) {
        int i =0;
        for(int j = 0; j < t.length() && i < s.length(); j++) {
            if(s.charAt(i) == t.charAt(j))
                i++;
        }
        return i == s.length();
    }

    public boolean isSubsequence2(String s, String t)
    {
        int curr = 0;  //找過的string不用在找了
        for(int i=0; i<s.length(); i++)
        {
            if(t.indexOf(s.charAt(i),curr) == -1) //從curr 之後開始找, 且找不到s 在 t 的剩餘部分
                return false;
            curr = t.indexOf(s.charAt(i),curr) + 1;
        }
        return true;
    }
}
