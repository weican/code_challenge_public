package LeetCode.HashMap;

import org.junit.Test;

import static org.junit.Assert.*;

public class twoSum1Test {

    @Test
    public void twoSum() {
        twoSum1 twoSum1 = new twoSum1();
        assertArrayEquals(new int[] {1,0}, twoSum1.twoSum(new int[] {2,7,11,15}, 9));
        assertArrayEquals(new int[] {1,0}, twoSum1.twoSum(new int[] {3,3}, 6));

    }
}