from typing import List


class Solution:
    def coinChange(self, coins: List[int], amount: int) -> int:
        # DP array initialized with a large value (amount + 1 means impossible case)
        dp = [amount + 1] * (20)
        # dp = [float('inf')] * (amount + 1)
        print(dp)
        dp[0] = 0  # Base case: 0 coins needed for amount 0

        for a in range(1, amount + 1):
            for coin in coins:
                if a >= coin:
                    dp[a] = min(dp[a], dp[a - coin] + 1)  # Choose the minimum coins needed
        
        return dp[amount] if dp[amount] != amount + 1 else -1  # Return -1 if impossible
    
    
if __name__ == "__main__":
    s = Solution()
    print(s.coinChange([1,2,5], 11))
