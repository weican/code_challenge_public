package LeetCode.HashMap;

import org.junit.Test;

import static org.junit.Assert.*;

public class IntersectionOfTwoArrays349Test {

    @Test
    public void intersection() {
        IntersectionOfTwoArrays349 intersectionOfTwoArrays349 = new IntersectionOfTwoArrays349();
        assertArrayEquals(new int[] {2}, intersectionOfTwoArrays349.intersection(new int[] {1,2,2,1}, new int[] {2,2}));
    }
}