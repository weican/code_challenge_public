package LeetCode.Palidrome;

public class PalindromicSubstrings647 {
    /*
    Given a string, your task is to count how many palindromic substrings in this string.

The substrings with different start indexes or end indexes are counted as different substrings even they consist of same characters.

Example 1:

Input: "abc"
Output: 3
Explanation: Three palindromic strings: "a", "b", "c".


Example 2:

Input: "aaa"
Output: 6
Explanation: Six palindromic strings: "a", "a", "a", "aa", "aa", "aaa".


Ans: 中央擴散法
https://leetcode.com/problems/palindromic-substrings/discuss/105688/Very-Simple-Java-Solution-with-Detail-Explanation
Lets take a string "aabaa"

Step 1: Start a for loop to point at every single character from where we will trace the palindrome string.
checkPalindrome(s,i,i); //To check the palindrome of odd length palindromic sub-string
checkPalindrome(s,i,i+1); //To check the palindrome of even length palindromic sub-string

Step 2: From each character of the string, we will keep checking if the sub-string is a palindrome and increment the palindrome count.
To check the palindrome, keep checking the left and right of the character if it is same or not.
     */
    public int countSubstrings(String s) {
        if(s == null || s.length() == 0) return 0;
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += countPalindrome(s, i, i); //To check the palindrome of odd length palindromic sub-string
            count += countPalindrome(s, i, i+1); //To check the palindrome of even length palindromic sub-string
        }
        return  count;
    }
    int countPalindrome(String str, int left, int right) {
        int count = 0;
        while (left >= 0 && right < str.length() && str.charAt(left) == str.charAt(right)) { //Check for the palindrome string
            left--;    //To trace string in left direction
            right++;    //To trace string in right direction
            count++; //Increment the count if palindromin substring found
        }

        return count;
    }
}
