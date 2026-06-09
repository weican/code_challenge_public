package LeetCode.ArrayAndString;

public class SurfaceAreaof3DShapes892 {

    public int surfaceArea(int[][] grid) {
        int res = 0;

        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 0) continue;
                //每个长方体只需要考虑自己的下方和右方相邻的长方体，然后减去2倍的重叠面积就可以了
                res -= direction(grid[i][j] ,grid, i + 1, j) * 2;
                res -= direction(grid[i][j] ,grid, i, j + 1) * 2;
                res += (grid[i][j] * 4) + 2;
            }
        }
        return res;
    }

    int direction(int value, int[][] grid, int m, int n) {

        if(m < 0 || m > grid.length -1 || n < 0 || n > grid[0].length -1) {
            return 0;
        }
        return Math.min(value, grid[m][n]);
    }
}
