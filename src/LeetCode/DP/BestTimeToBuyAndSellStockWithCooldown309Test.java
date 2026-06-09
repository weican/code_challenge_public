package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class BestTimeToBuyAndSellStockWithCooldown309Test {

    @Test
    public void maxProfit() {
        BestTimeToBuyAndSellStockWithCooldown309 bestTimeToBuyAndSellStockWithCooldown309 = new BestTimeToBuyAndSellStockWithCooldown309();
        assertEquals(3, bestTimeToBuyAndSellStockWithCooldown309.maxProfit(new int[] {1,2,3,0,2}));
    }
}