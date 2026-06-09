package LeetCode.DFS_BFS;

import org.junit.Test;

import static org.junit.Assert.*;

public class NumberofIslands200Test {

    @Test
    public void numIslands() {
        NumberofIslands200 numberofIslands200 = new NumberofIslands200();
        char[][] arr = {
                {'1','1','1','1','0'},
                {'1','1','0','1','0'},
                {'1','1','0','0','0'},
                {'0','0','0','0','0'}};

        assertEquals(1, numberofIslands200.numIslands(arr));
    }
}