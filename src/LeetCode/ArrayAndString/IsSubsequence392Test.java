package LeetCode.ArrayAndString;

import org.hamcrest.core.Is;
import org.junit.Test;

import static org.junit.Assert.*;

public class IsSubsequence392Test {
    IsSubsequence392 isSubsequence392 = new IsSubsequence392();

    @Test
    public void isSubsequence() {

        assertEquals(true, isSubsequence392.isSubsequence("abc", "ahbgdc"));
        assertEquals(false, isSubsequence392.isSubsequence("aec", "ahbgdc"));
    }

    @Test
    public void isSubsequence2() {

        assertEquals(true, isSubsequence392.isSubsequence2("abc", "ahbgdc"));
        assertEquals(false, isSubsequence392.isSubsequence2("aec", "ahbgdc"));
    }
}
