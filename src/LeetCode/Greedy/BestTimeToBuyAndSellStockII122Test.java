package LeetCode.Greedy;

import org.junit.Test;

import static org.junit.Assert.*;

public class BestTimeToBuyAndSellStockII122Test {

    @Test
    public void maxProfit() {
        BestTimeToBuyAndSellStockII122 bestTimeToBuyAndSellStockII = new BestTimeToBuyAndSellStockII122();

        assertEquals(7, bestTimeToBuyAndSellStockII.maxProfit(new int[] {7,1,5,3,6,4}));
    }
}