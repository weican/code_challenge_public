package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class PaintHouse256Test {

    @Test
    public void minCost() {
        PaintHouse256 paintHouse256 = new PaintHouse256();

        /*
        [
                red blue green
        house1 [14,  2,   11],
        house2 [11,  14,   5],
        house3 [14,  3,   10]]
         */
        int[][] costs = new int[][] {
                {17,2,17},
                {16,16,5},
                {14,3,19}};
        assertEquals(10, paintHouse256.minCost(costs));
    }
}