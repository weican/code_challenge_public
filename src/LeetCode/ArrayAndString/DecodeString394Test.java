package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class DecodeString394Test {

    @Test
    public void decodeString() {

        DecodeString394 decodeString394 = new DecodeString394();

//        assertEquals("aaabcbc", decodeString394.decodeString("3[a]2[bc]"));
//        assertEquals("accaccacc", decodeString394.decodeString("3[a2[c]]"));
        assertEquals("abcabc", decodeString394.decodeString("3[abc]]"));
    }
}