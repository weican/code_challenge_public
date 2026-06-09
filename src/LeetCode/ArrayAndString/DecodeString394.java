package LeetCode.ArrayAndString;

import java.util.LinkedList;

public class DecodeString394 {
    /*
    Given an encoded string, return its decoded string.

The encoding rule is: k[encoded_string], where the encoded_string inside the square brackets is being repeated exactly k times.
Note that k is guaranteed to be a positive integer.

You may assume that the input string is always valid; No extra white spaces, square brackets are well-formed, etc.

Furthermore, you may assume that the original data does not contain any digits
and that digits are only for those repeat numbers, k. For example, there won't be input like 3a or 2[4].

Examples:

s = "3[a]2[bc]", return "aaabcbc".
s = "3[a2[c]]", return "accaccacc".
s = "2[abc]3[cd]ef", return "abcabccdcdcdef".
     */
    public String decodeString(String s) {

        StringBuilder result = new StringBuilder();
        LinkedList<int[]> stack = new LinkedList<>();
        int num = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(Character.isDigit(c)) {
//                num = Character.getNumericValue(c);  // exception -> "100[leetcode]"
                num = num * 10 + c - '0';
            } else if(c == '[') {
                stack.addLast(new int[] {num, result.length()});
                num = 0;
            } else if(c == ']') {
                int[] multiplier = stack.removeLast();
                int count = multiplier[0];
                int start = multiplier[1];
                int end = result.length();
                for(int k = 0; k < count - 1; k++) {
                    for (int j = start; j < end; j++) {
                        result.append(result.charAt(j));
                    }
                }
            }
            else result.append(c);
        }

        return result.toString();
    }
}
