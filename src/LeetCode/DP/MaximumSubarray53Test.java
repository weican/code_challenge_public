package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class MaximumSubarray53Test {

    @Test
    public void run() {
        MaximumSubarray53 maximumSubarray53 = new MaximumSubarray53();

        assertEquals(6, maximumSubarray53.maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
        assertEquals(6, maximumSubarray53.maxSubArray2(new int[]{-2,1,-3,4,-1,2,1,-5,4}));

    }

}