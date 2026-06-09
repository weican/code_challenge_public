package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class AddStrings415Test {

    @Test
    public void addStrings() {
        AddStrings415 addStrings415 = new AddStrings415();

        assertEquals("130", addStrings415.addStrings("123", "7"));
        assertEquals("130", addStrings415.addStrings2("199", "1"));
    }
}