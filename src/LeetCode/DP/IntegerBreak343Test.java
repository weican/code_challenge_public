package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class IntegerBreak343Test {

    @Test
    public void integerBreak() {
        IntegerBreak343 integerBreak343 = new IntegerBreak343();

        assertEquals(36, integerBreak343.integerBreak(10));
        assertEquals(36, integerBreak343.integerBreak2(10));
    }
}