package LeetCode.Parentheses;

import org.junit.Test;

import static org.junit.Assert.*;

public class ValidParentheses20Test {

    @Test
    public void isValid() {
        ValidParentheses20 validParentheses20 = new ValidParentheses20();

        assertEquals(true, validParentheses20.isValid("()[]{}"));
    }
}