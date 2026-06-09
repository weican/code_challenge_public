package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class CoinChange322Test {

    @Test
    public void coinChange() {

        CoinChange322 coinChange322 = new CoinChange322();

        assertEquals(3, coinChange322.coinChange(new int[] {1,2,5}, 11));
    }
}