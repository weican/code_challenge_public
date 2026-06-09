package LeetCode.Greedy;

import org.junit.Test;

import static org.junit.Assert.*;

public class CanPlaceFlowers605Test {

    @Test
    public void canPlaceFlowers() {
        CanPlaceFlowers605 canPlaceFlowers605 = new CanPlaceFlowers605();
        assertEquals(false , canPlaceFlowers605.canPlaceFlowers(new int[] {1,0,0,0,1},2));
        assertEquals(true, canPlaceFlowers605.canPlaceFlowers(new int[] {1,0,0,0,1},1));
    }
}