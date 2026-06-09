package LeetCode.SubString;

import org.junit.Test;

import static org.junit.Assert.*;

public class MaxConsecutiveOnes485Test {

    @Test
    public void findMaxConsecutiveOnes() {
        MaxConsecutiveOnes485 max = new MaxConsecutiveOnes485();
//        assertEquals(3, max.findMaxConsecutiveOnes(new int[]{1,1,0,1,1,1}));
        assertEquals(2, max.findMaxConsecutiveOnes(new int[]{1,0,1,1,0,1}));
    }
}