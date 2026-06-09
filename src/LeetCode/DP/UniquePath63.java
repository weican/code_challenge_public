package LeetCode.DP;

public class UniquePath63 {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {

        /*

         1. set first row and column as 1, if the value is 1 then set to 0
         2. 如果目前的value is 0，則目前的value會從 top and left 取得並相加
            否則就是障礙物，將目前address設定為0
         3. 最後到終點的address 取得總數


           0 0 0
           0 1 0
           0 0 0

           1 1 1
           1 0 1
           1 1 2


         */

        int R = obstacleGrid.length;
        int C = obstacleGrid[0].length;

        if(obstacleGrid[0][0] == 1) return 0;
        obstacleGrid[0][0] = 1;

        for(int i = 0; i < R; i++) {
            obstacleGrid[i][0] = (obstacleGrid[i][0] == 0 && obstacleGrid[i - 1][0] == 1) ? 1 : 0;
        }

        for (int i = 1; i < C; i++) {
            obstacleGrid[0][i] = (obstacleGrid[0][i] == 0 && obstacleGrid[0][i - 1] == 1) ? 1 : 0;
        }

        for(int i = 1; i < R; i++) {
            for(int j = 1; j < C; j++) {
                if(obstacleGrid[i][j] == 0)
                    obstacleGrid[i][j] = obstacleGrid[i-1][j] + obstacleGrid[i][j-1];
                else
                    obstacleGrid[i][j] = 0;
            }
        }

        return obstacleGrid[C-1][R-1];

    }
}
