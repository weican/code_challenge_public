package LeetCode.DP;

import java.util.Arrays;

public class BestTimetoBuyandSellStock121 {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int i = 0; i < n; i++) {
            if(i-1 == -1) {
                // 根据状态转移方程可得：
                //   dp[i][0]
                // = max(dp[-1][0], dp[-1][1] + prices[i])
                // = max(0, -infinity + prices[i]) = 0
                dp[i][0] = 0;
                // 根据状态转移方程可得：
                //   dp[i][1]
                // = max(dp[-1][1], dp[-1][0] - prices[i])
                // = max(-infinity, 0 - prices[i])
                // = -prices[i]
                dp[i][1] = -prices[i];
            continue;
            }
            dp[i][0] = Math.max(dp[i-1][0], dp[i-1][1] + prices[i]);
            dp[i][1] = Math.max(dp[i-1][1], -prices[i]);
        }
        System.out.print(Arrays.deepToString(dp));
        return dp[n-1][0];
    }
}
