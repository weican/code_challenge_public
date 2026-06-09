package LeetCode.Math;

import org.junit.Test;

import static org.junit.Assert.*;

public class SuperUglyNumber313Test {

    @Test
    public void nthSuperUglyNumber() {
        SuperUglyNumber313 superUglyNumber313 = new SuperUglyNumber313();

        assertEquals(32, superUglyNumber313.nthSuperUglyNumber(12, new int[] {2,7,13,19}));
    }
}