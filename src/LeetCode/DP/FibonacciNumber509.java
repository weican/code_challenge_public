package LeetCode.DP;

import java.util.HashMap;
import java.util.*;

public class FibonacciNumber509 {
    Map<Integer, Integer> map = new HashMap<>();
    public int fib(int N) {
        if(map.containsKey(N))
            return map.get(N);
        if(N == 0)
            return 0;
        if(N == 1)
            return 1;

        Integer sum = fib(N - 1) + fib(N - 2);
        map.put(N, sum);

        return sum;
    }

    //DP
    public int fib2(int n) {
        if(n == 0 || n == 1) {
            // base case
            return n;
        }

        // 分别代表 dp[i - 1] 和 dp[i - 2]
        int dp_i_1 = 1, dp_i_2 = 0;
        for(int i = 2; i <= n; i++) {
            // dp[i] = dp[i - 1] + dp[i - 2];
            int dp = dp_i_1+dp_i_2;
            dp_i_2 = dp_i_1;
            dp_i_1 = dp;
        }
        return dp_i_1;
    }
}
