package LeetCode.DFS_BFS;

public class CountSubIslands1905 {

    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int res = 0;
        for(int i = 0; i < grid1.length; i++) {
            for(int j = 0; j < grid1[0].length; j++) {
                if(grid2[i][j] == 1 && grid1[i][j] == 0)
                    dfs(grid2, i, j);
            }
        }

        for(int i = 0; i < grid1.length; i++) {
            for(int j = 0; j < grid1[0].length; j++) {
                if(grid2[i][j] == 1) {
                    dfs(grid2, i, j);
                    res++;
                }
            }
        }

        return res;
    }

    void dfs(int[][] grid, int i, int j) {
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length) {
            return;
        }

        if(grid[i][j] == 0)
            return;

        if(grid[i][j] == 1) {
            grid[i][j] = 0;
        }

        dfs(grid, i + 1,j);
        dfs(grid, i - 1,j);
        dfs(grid, i,j + 1);
        dfs(grid, i,j - 1);

    }
}
