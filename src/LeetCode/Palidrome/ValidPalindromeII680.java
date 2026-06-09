package LeetCode.Palidrome;

public class ValidPalindromeII680 {
    /*
    Given a non-empty string s, you may delete at most one character. Judge whether you can make it a palindrome.

Example 1:
Input: "aba"
Output: True

Example 2:
Input: "abca"
Output: True

Explanation: You could delete the character 'c'.
Note:
The string will only contain lowercase characters a-z. The maximum length of the string is 50000.

ANS:
Just maintain 2 pointers i.e for start and end of string
Keep checking if they are same

If they are Same - then just check inside and keep going till you reach the center(left==right)(if odd string) or left>right (if even string)
If they are NOT same : You now have 2 options
2.1) Remove Left Element and Check for the Rest of String OR
2.2) Remove Right Element and Check for the Rest of the string.
If either of them dont give palindrome then its not a palindorme.

先假設他是 Palindrome, 先用while 進行left++, right--, 當碰到不相等的時候，nextLeft+1 or nextRight-1 先跳過去，然後繼續scan到結束

     */
    public boolean validPalindrome(String s) {

        int len = s.length();
        if(len <= 2) return true;

        int left = 0, right = len - 1;

        while(left < right) {

            //Both first and last element match
            if(s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            }
            else { // One of the element is not matching
                int nextLeft = left+1, nextRight = right;
                //Removing Left
                while (nextLeft <= nextRight && s.charAt(nextLeft) == s.charAt(nextRight)) {
                    nextLeft++;
                    nextRight--;
                }
                if(nextLeft >= nextRight)
                    return true;
                nextLeft = left;
                nextRight = right - 1;
                //Removing Right
                while (nextLeft <= nextRight && s.charAt(nextLeft) == s.charAt(nextRight)) {
                    nextLeft++;
                    nextRight--;
                }
                if(nextLeft >= nextRight)
                    return true;

                return false;
            }
        }
        return true; //It was already a Palindrome

    }
}
