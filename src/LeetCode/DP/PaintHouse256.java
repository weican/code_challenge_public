package LeetCode.DP;

public class PaintHouse256 {

    /*
    There are a row of n houses, each house can be painted with one of the three colors: red, blue or green.
    The cost of painting each house with a certain color is different.
    You have to paint all the houses such that no two adjacent houses have the same color.

The cost of painting each house with a certain color is represented by a n x 3 cost matrix.
For example,
costs[0][0] is the cost of painting house 0 with color red;
costs[1][2] is the cost of painting house 1 with color green, and so on… Find the minimum cost to paint all houses.

Note: All costs are positive integers.

Input: [[17,2,17],[16,16,5],[14,3,19]]
Output: 10
Explanation: Paint house 0 into blue, paint house 1 into green, paint house 2 into blue.
             Minimum cost: 2 + 5 + 3 = 10.

     */

    /*
    1 用动态规划来实现，如果dp[i][j]表示给第i+1个房子刷颜色j，则上一个房子肯定是刷颜色j+1或者是j+2，
    即dp[i-1][j+1]或者dp[i-1][j+2]，所以dp[i][j]=min(dp[i-1][j+1], dp[i-1][j+2])+dp[i][j]

2 注意当涂第i+1个房子的时候，会有三种选择，基于这三种选择中的任何一个，前面都有涂另外两种颜色的最小cost。
  比如当前房子想涂红色，那当前房子涂红色的最小cost=min（pre涂蓝色最小cost，pre涂绿色最小cost）+ 当前涂红色cost

3 也就是说对于第一所房子来说，我们有三种选择，将有三种cost，到第二所房子的时候，我们也会有三种选择：

    第二所涂红色，cost = min（第一所涂蓝色cost，第一所涂绿色cost）+ 第二所涂红色cost

    第二所涂蓝色，cost = min（第一所涂红色cost，第一所涂绿色cost）+ 第二所涂蓝色cost

    第二所涂绿色，cost = min（第一所涂红色cost，第一所涂蓝色cost）+ 第二所涂绿色cost

4 依次下去，到最后一所房子的时候，有三种选择，然后有三个cost，选择最小cost的那个颜色

5 pre = costs[0][:]是指把costs的第一排的值全部复制到pre中

6 now =[0]*3代表初始化一个list，[0,0,0]

7 更新的时候，一个一个更新now[0], now[1], now[2]

作者：云端漫步_b5aa
链接：https://www.jianshu.com/p/f1094e7a4c65
来源：简书
著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。
     */


    public int minCost(int[][] costs) {
        if (costs == null || costs.length == 0) {
            return 0;
        }

        int[][] dp = new int[costs.length][3];

        dp[0][0] = costs[0][0];
        dp[0][1] = costs[0][1];
        dp[0][2] = costs[0][2];

        for (int i = 1; i < costs.length; i++) {
            dp[i][0] = costs[i][0] + Math.min(dp[i - 1][1], dp[i - 1][2]);
            dp[i][1] = costs[i][1] + Math.min(dp[i - 1][0], dp[i - 1][2]);
            dp[i][2] = costs[i][2] + Math.min(dp[i - 1][0], dp[i - 1][1]);
        }

        return Math.min(dp[costs.length - 1][0], Math.min(dp[costs.length - 1][1], dp[costs.length - 1][2]));
    }
}
