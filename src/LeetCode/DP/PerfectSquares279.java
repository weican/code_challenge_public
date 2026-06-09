package LeetCode.DP;

import java.util.Arrays;

public class PerfectSquares279 {
    /*
    Given a positive integer n, find the least number of perfect square numbers (for example, 1, 4, 9, 16, ...) which sum to n.

Example 1:

Input: n = 12
Output: 3
Explanation: 12 = 4 + 4 + 4.
Example 2:

Input: n = 13
Output: 2
Explanation: 13 = 4 + 9.
     */
    /*
    根据四平方和定理，任意一个正整数均可表示为4个整数的平方和，其实是可以表示为4个以内的平方数之和，那么就是说返回结果只有 1,2,3 或4其中的一个
    采用动态规划实现。用 dp[i] 数组存储第 i 个数的完美平方数。
    递推式为：dp[i] = Math.max(dp[j] + dp[i-j], dp[i]，认为 i 的完全平方数是从和为 i 的两个完全平方数 dp[j] 和 dp[i-j]之和，
    然后从中取最小
     */
    public int numSquares(int n) {

        int[] dp = new int[n+1];

        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[1] = 1;
        for(int i = 1; i <= n; i++) {
            int sqr = (int)Math.sqrt(i);
            if(sqr * sqr == i)
                dp[i] = 1;  //如果 i 本身是个平方数，就将 dp[i] 置1
            else
                for(int j = 1; j <= i/2; j++) {
                    dp[i] = Math.min(dp[j] + dp[i-j], dp[i]); //从0开始遍历所有和为 i 的 dp，使得 dp[i]取最小
                }
        }

        return dp[n];
    }

    public int numSquares2(int n) {
        /*
        https://blog.csdn.net/happyaaaaaaaaaaa/article/details/51584790
        r              r                          r                                       r
        1     2    3   4     5    6     7    8    9    10    11   12    13   14    15    16
               r    r         r    r     r    r          r     r    r     r    r     r
        1*1  1+1  2+1  2*2  1+4  2+4   3+4  4+4  3*3   1+9   2+9  8+4   4+9  5+9   6+9   4*4
        如图所示，红色部分表示平方数，所有的完美平方数都可以看做一个普通数加上一个完美平方数，
        那么递推式就变为了：dp[i + j * j] = Math.min(dp[i] + 1, dp[i + j * j])，

显然这种方案减少了不少计算量：
         */

        int[] dp = new int[n+1];

        Arrays.fill(dp, Integer.MAX_VALUE);

        for(int i = 0; i * i <= n; i++) {  //對每個平方和 assign value 1
            dp[i * i] = 1;
        }

        System.out.println(Arrays.toString(dp));

        for(int i = 1; i <= n; i++) {
            for(int j = 1; i+(j*j) <= n; j++) {  //對每個平方和的下一個進行計算
                dp[i+j*j] = Math.min(dp[i] + 1, dp[i+j*j]);  // replace INT_MAX
            }
        }
        System.out.println(Arrays.toString(dp));
        return dp[n];
    }

    public int numSquares3(int n) {
        // BEST solution
        //https://leetcode.com/problems/perfect-squares/discuss/317378/Java-3-solutions-BFS-DP-Maths-with-explanation
// Lagrange's Four Square theorem : every positive integer can be written as the sum of at most four squares
        // answer to this question can be 1 or 2 or 3 or 4 only.


        if(n == 0) return 0;

        // case 1:
        if(isSqrt(n)) return 1;

        // case 2 :If answer is 2 => one factor has to be (int)square_root and remaining other number has to be a perfect square
        for(int i=1; i<=Math.sqrt(n); i++){
            if(isSqrt(n-(i*i))) return 2;
        }

        // case 4: a positive integer can be expressed as the sum of three squares if and only if it is not of the form 4^k(8m+7)
        // for some int k and m see "not of" in above line

        // in order to pass 28 as 4
        while(n%4 ==0)
            n=n/4;

        if(n%8 == 7){
            return 4;    // handling 4^k
        }

        // case 3
        return 3;
    }

    private boolean isSqrt(int n){
        int sqrt = (int)Math.sqrt(n);

        return n-(sqrt*sqrt)==0;
    }
}
