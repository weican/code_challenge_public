package LeetCode.Parentheses;

import java.util.Stack;

public class ValidParentheses20 {
    /*
    Given a string containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.

An input string is valid if:

Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Note that an empty string is also considered valid.

Example 1:

Input: "()"
Output: true
Example 2:

Input: "()[]{}"
Output: true
Example 3:

Input: "(]"
Output: false
Example 4:

Input: "([)]"
Output: false
Example 5:

Input: "{[]}"
Output: true

只要進來是 ([{ 就把相反的丟到stack })]
如果近來是  })] 就可以pop掉。
只要最後check stack.isEmpty

     */
    public boolean isValid(String s) {
        if(s == null || s.length() == 0) return true;

        Stack<Character> stack = new Stack<>();

        for(Character c : s.toCharArray()) {

            switch (c) {
                case '(':
                    stack.push(')'); break;
                case '{':
                    stack.push('}'); break;
                case '[':
                    stack.push(']'); break;
                default:
                    if(!stack.isEmpty() && stack.peek() == c)
                        stack.pop();
                    else return false;
            }

        }

        return stack.isEmpty();

    }
}
