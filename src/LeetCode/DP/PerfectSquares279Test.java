package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class PerfectSquares279Test {

    @Test
    public void numSquares() {
        PerfectSquares279 perfectSquares279 = new PerfectSquares279();

        assertEquals(3, perfectSquares279.numSquares(12));
        assertEquals(3, perfectSquares279.numSquares2(12));
        assertEquals(3, perfectSquares279.numSquares3(12));
    }
}