package LeetCode.DP;

public class RangeSumQuery2DImmutable304 {
    /*
    Given a 2D matrix matrix, find the sum of the elements inside the rectangle defined by its upper left corner (row1, col1) and lower right corner (row2, col2).

Range Sum Query 2D
The above rectangle (with the red border) is defined by (row1, col1) = (2, 1) and (row2, col2) = (4, 3), which contains sum = 8.

Example:
Given matrix = [
  [3, 0, 1, 4, 2],
  [5, 6, 3, 2, 1],
  [1, 2, 0, 1, 5],
  [4, 1, 0, 1, 7],
  [1, 0, 3, 0, 5]
]

sumRegion(2, 1, 4, 3) -> 8
sumRegion(1, 1, 2, 2) -> 11
sumRegion(1, 2, 2, 4) -> 12
Note:
You may assume that the matrix does not change.
There are many calls to sumRegion function.
You may assume that row1 ≤ row2 and col1 ≤ col2.
     */
    int [][] dp;
    public RangeSumQuery2DImmutable304(int[][] matrix) {
        if(matrix==null || matrix.length==0||matrix[0].length==0)
            return;
        int m = matrix.length;
        int n = matrix[0].length;
        dp = new int[m+1][n+1];

        for(int i = 1; i <= m; i++) {
            for(int j = 1; j <= n; j++) {
                dp[i][j] = dp[i -1][j] + dp[i][j-1] - dp[i-1][j-1] + matrix[i -1][j-1];
            }
        }

    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        if(this.dp==null)
            return 0;

        int iMin = Math.min(row1, row2);
        int iMax = Math.max(row1, row2);

        int jMin = Math.min(col1, col2);
        int jMax = Math.max(col1, col2);
        return dp[iMax+1][jMax+1] - dp[iMax+1][jMin] - dp[iMin][jMax+1] + dp[iMin][jMin];
    }

    int[][] preSum;

    public void NumMatrix1(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        if(m == 0 || n == 0) return;
        preSum = new int[m+1][n+1];
        // 构造前缀和矩阵

        for(int i = 1; i <=m; i++) {
            for(int j = 1; j <=n; j++) {
                // 计算每个矩阵 [0, 0, i, j] 的元素和
                preSum[i][j] = preSum[i-1][j] + preSum[i][j-1] + matrix[i - 1][j - 1] - preSum[i-1][j-1];
            }
        }

    }
    // 计算子矩阵 [x1, y1, x2, y2] 的元素和
    public int sumRegion1(int x1, int y1, int x2, int y2) {
        // 目标矩阵之和由四个相邻矩阵运算获得
        return preSum[x2+1][y2+1] - preSum[x1][y2+1] - preSum[x2+1][y1] + preSum[x1][y1];
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */