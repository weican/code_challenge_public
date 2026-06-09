package LeetCode.Overlap;

import org.junit.Test;

import static org.junit.Assert.*;

public class RectangleOverlap836Test {

    @Test
    public void isRectangleOverlap() {
        RectangleOverlap836 rectangleOverlap836 = new RectangleOverlap836();

        assertEquals(true, rectangleOverlap836.isRectangleOverlap2(new int[]{0,0,2,2}, new int[] {1,1,3,3}));
    }
}