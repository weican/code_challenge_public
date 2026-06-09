package LeetCode.Palidrome;

public class ValidPalindrome125 {
    /*
Given a string, determine if it is a palindrome, considering only alphanumeric characters and ignoring cases.

Note: For the purpose of this problem, we define empty string as valid palindrome.

Example 1:
Input: "A man, a plan, a canal: Panama"
Output: true

Example 2:
Input: "race a car"
Output: false

//2 point, 1 from first, another from end
//remove number and lower case

     */
    public boolean isPalindrome(String s) {
        if(s.isEmpty() || s.length() == 1) return true;

        int left = 0;
        int right = s.length() -1;

        while( left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {  // find letter or digit in left
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) { // find letter or digit in right
                right--;
            }
            if(Character.toLowerCase(s.charAt(right)) != Character.toLowerCase(s.charAt(left)))
                return false;
            left++;
            right--;

        }
        return true;
    }
}
