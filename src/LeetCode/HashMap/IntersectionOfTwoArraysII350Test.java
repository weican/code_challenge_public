package LeetCode.HashMap;

import org.junit.Test;

import static org.junit.Assert.*;

public class IntersectionOfTwoArraysII350Test {

    @Test
    public void intersect() {
        IntersectionOfTwoArraysII350 intersectionOfTwoArrays350 = new IntersectionOfTwoArraysII350();
        assertArrayEquals(new int[] {2,2}, intersectionOfTwoArrays350.intersect(new int[] {1,2,2,1}, new int[] {2,2}));
    }
}