package LeetCode.Palidrome;

import org.junit.Test;

import static org.junit.Assert.*;

public class PalindromicSubstrings647Test {

    @Test
    public void countSubstrings() {
        PalindromicSubstrings647 palindromicSubstrings647 = new PalindromicSubstrings647();

        assertEquals(3, palindromicSubstrings647.countSubstrings("abc"));
        assertEquals(6, palindromicSubstrings647.countSubstrings("aaa"));

    }
}