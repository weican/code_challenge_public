package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class LongestIncreasingSubsequence300Test {

    @Test
    public void lengthOfLIS() {
        LongestIncreasingSubsequence300 lis = new LongestIncreasingSubsequence300();

        assertEquals(4, lis.lengthOfLIS(new int[] {10,9,2,5,3,7,101,18}));
        assertEquals(4, lis.lengthOfLIS2(new int[] {10,9,2,5,3,7,101,18}));

    }
}