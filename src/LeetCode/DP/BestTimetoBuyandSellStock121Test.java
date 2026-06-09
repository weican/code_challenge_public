package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class BestTimetoBuyandSellStock121Test {

    @Test
    public void maxProfit() {
        BestTimetoBuyandSellStock121 stock = new BestTimetoBuyandSellStock121();

        assertEquals(5, stock.maxProfit(new int[] {7,1,5,3,6,4}));
    }
}