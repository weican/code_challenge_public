package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class ReverseString344Test {

    @Test
    public void reverseString() {
        ReverseString344 reverseString344 = new ReverseString344();

        char[] c = new char[] {'h','e','l','l','o'};
        reverseString344.reverseString(c);
        assertArrayEquals(new char[] {'o','l','l','e','h'}, c);
    }
}