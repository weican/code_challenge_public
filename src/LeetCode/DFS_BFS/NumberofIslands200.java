package LeetCode.DFS_BFS;

import java.util.LinkedList;

public class NumberofIslands200 {
    /*
    Given a 2d grid map of '1's (land) and '0's (water), count the number of islands.
    An island is surrounded by water and is formed by connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are all surrounded by water.

Example 1:

Input:
11110
11010
11000
00000

Output: 1
Example 2:

Input:
11000
11000
00100
00011

Output: 3
     */
    /*
    Using Flood Fill algorithm:
    time: O(m * n), you have to transverse every cell
    space: O(m * n) for worst-case
     */
    public int numIslands(char[][] grid) {

        int count = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == '1') {

//                    dfsFill(grid,i, j);
                    bfsFill(grid,i, j);
                    count++;
                }
            }
        }

        return count;
    }

    private void dfsFill(char[][] grid, int i, int j) {
        if(i >= 0 && j >= 0 && i < grid.length && j < grid[0].length && grid[i][j] == '1') {
            grid[i][j] = '0';
            dfsFill(grid,i+1,j);
            dfsFill(grid,i,j+1);
            dfsFill(grid,i-1,j);
            dfsFill(grid,i,j-1);
        }
    }
/*

这种类似迷宫遍历的题目 DFS 和 BFS 两对好基友肯定是形影不离的，那么 BFS 搞起。其实也很简单，
就是在遍历到 ‘1’ 的时候，且该位置没有被访问过，那么就调用一个 BFS 即可，
借助队列 queue 来实现，现将当前位置加入队列，然后进行 while 循环，将队首元素提取出来，
并遍历其周围四个位置，若没有越界的话，就将 visited 中该邻居位置标记为 true，并将其加入队列中等待下次遍历即可，
参见代码如下：
time: O(m * n), you have to transverse every cell
space: O(m * n) for worst-case

 */
    private void bfsFill(char[][] grid,int x, int y){
        grid[x][y] = '0';
        int n = grid.length;
        int m = grid[0].length;

        LinkedList<Integer> queue = new LinkedList<>();
        int code = x * m + y;
        queue.offer(code);

        while(!queue.isEmpty()) {
            code = queue.poll();
            int i = code/m;
            int j = code%m;
            if(i > 0 && grid[i-1][j] == '1') {
                queue.offer((i-1) * m + j);
                grid[i-1][j] = '0';
            }

            if(i < n-1 && grid[i+1][j] == '1') {
                queue.offer((i+1) * m + j);
                grid[i+1][j] = '0';
            }
            if(j > 0 && grid[i][j-1] == '1') {
                queue.offer(i * m + j -1);
                grid[i][j-1] = '0';

            }
            if(j < m -1 && grid[i][j+1] == '1') {
                queue.offer(i * m + j +1);
                grid[i][j+1] = '0';
            }
        }


    }


    public int numIslands2(char[][] grid) {
        int res = 0;
        int m = grid.length;
        int n = grid[0].length;

        for(int i = 0; i < m; i++)  {
            for(int j = 0; j < n; j++) {
                // 每发现一个岛屿，岛屿数量加一
                if(grid[i][j] == '1') {
                    // 然后使用 DFS 将岛屿淹了
                    dfs(grid, i, j);
                    res +=1;
                }
            }
        }

        return res;
    }

    // 从 (i, j) 开始，将与之相邻的陆地都变成海水
    void dfs(char[][] grid, int i, int j) {
        if(i >= grid.length  || j >= grid[0].length || i < 0 || j < 0) {
            // 超出索引边界
            return;
        }
        if(grid[i][j] == '1') {
            // 已经是海水了
            return;
        }
        // 淹没上下左右的陆地
        grid[i][j] = '0';
        dfs(grid, i - 1, j);
        dfs(grid, i + 1, j);
        dfs(grid, i, j - 1);
        dfs(grid, i, j + 1);
    }
}
