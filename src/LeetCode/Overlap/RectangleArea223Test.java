package LeetCode.Overlap;

import org.junit.Test;

import static org.junit.Assert.*;

public class RectangleArea223Test {

    @Test
    public void computeArea() {
        RectangleArea223 rectangleArea223 = new RectangleArea223();

        assertEquals(45, rectangleArea223.computeArea(-3,0,3,4,0,-1,9,2));
    }
}