package LeetCode.DP;

import java.util.Arrays;

public class CoinChange322 {
    /*
    You are given coins of different denominations and a total amount of money amount. Write a function to compute the fewest number of coins that you need to make up that amount. If that amount of money cannot be made up by any combination of the coins, return -1.

Example 1:

Input: coins = [1, 2, 5], amount = 11
Output: 3
Explanation: 11 = 5 + 5 + 1
Example 2:

Input: coins = [2], amount = 3
Output: -1
Note:
You may assume that you have an infinite number of each kind of coin.
     */
/*
Amazon's code assert
 we can use dp bottom up
 To use a array keeps minimum counts for amounts.

 我們可以用array 去存每個數字的最小數量。然後用loop去對每個amount 找出最小的數量
 ex:
     0 = 0種
     1 = 1
     2 = 1
     3 = 2
     4 = 2
     5 = 1
     ...
     10 = 2
     11 = 3 -> min( 2 + 1, 12 )
 https://www.youtube.com/watch?v=jgiZlGzXMBw
 */
    public int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount+1];  // store the minimum counts

        Arrays.fill(dp, amount + 1);  // set arbitrary number
        dp[0] = 0;  // 0 = no any count
        for (int i = 1; i < dp.length; i++) {

            for (int j = 0; j < coins.length; j++) {
                if(i >= coins[j])
                    dp[i] = Math.min(dp[i], dp[i - coins[j]] + 1);
            }

        }

        return dp[amount] == dp.length ? -1 : dp[amount];
    }

    // top to button
    int[] memo;
    public int coinChange2(int[] coins, int amount) {
        memo = new int[amount+1];
        // dp 数组全都初始化为特殊值
        Arrays.fill(memo, -666);
        return dp(coins, amount);

    }
    int dp(int[] coins,int amount) {
        if(amount == 0) return 0;
        if(amount < 0) return -1;
        // 查备忘录，防止重复计算
        if(memo[amount] != -666) {
            return memo[amount];
        }

        int res = Integer.MAX_VALUE;
        for(int coin : coins) {
            // 计算子问题的结果
            int sub = dp(coins, amount - coin);
            // 子问题无解则跳过
            if(sub == -1) continue;
            // 在子问题中选择最优解，然后加一
            res = Math.min(res, sub+1);
        }
        // 把计算结果存入备忘录
        memo[amount] = (res==Integer.MAX_VALUE)? -1: res;
        return memo[amount];
    }

    //button up
    public int coinChange3(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        // 数组大小为 amount + 1，初始值也为 amount + 1
        Arrays.fill(dp,amount+1);
        // base case
        dp[0] = 0;
        // 外层 for 循环在遍历所有状态的所有取值
        for(int i = 0; i < dp.length; i++){
            // 内层 for 循环在求所有选择的最小值
            for(int coin : coins) {
                // 子问题无解，跳过
                if(i - coin < 0) continue;

                dp[i] = Math.min(dp[i], 1 + dp[i-coin]);
            }
        }

        return dp[amount] == amount+1? -1 : dp[amount];
    }
}
