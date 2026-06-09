package LeetCode.SubString;

import org.junit.Test;

import static org.junit.Assert.*;

public class MaxConsecutiveOnesIII1004Test {

    @Test
    public void longestOnes() {

        MaxConsecutiveOnesIII1004 maxConsecutiveOnesIII1004 = new MaxConsecutiveOnesIII1004();

        assertEquals(6, maxConsecutiveOnesIII1004.longestOnes(new int[] {1,1,1,0,0,0,1,1,1,1,0},2));
//        assertEquals(5, maxConsecutiveOnesIII1004.longestOnes(new int[] {1,1,0,0,0,1,0,1,1,0},2));
    }
}