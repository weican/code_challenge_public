package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class ImplementstrStr28Test {

    @Test
    public void strStr() {
        ImplementstrStr28 implementstrStr28 = new ImplementstrStr28();

//        assertEquals(0, implementstrStr28.strStr("", ""));
//        assertEquals(-1, implementstrStr28.strStr("a", ""));
        assertEquals(4, implementstrStr28.strStr("mississippi", "issip"));
    }
}