package LeetCode.DP;

public class ClimbStairs70 {

    public int climbStairs(int n) {

        return dp(0,n);
    }

    public int climbStairsWithOutDP(int n) {
        if(n == 0) return 0;
        int[] temp = new int[n + 1];
        temp[0] = 1;
        temp[1] = 2;

        for(int i = 2; i < n; i++) {
            temp[i] = temp[i - 1] + temp[i - 2];
        }

        return temp[n-1];

    }

    public int dp(int i, int n) {
        /*
           0
          /  \
         1    2
        / \  / \
       2   3 3  4
      /
     3
         */
        if(i > n) return 0;

        if(i == n) return 1;

        return dp(i + 1, n) + dp(i+2, n);
    }


}
