package LeetCode.DFS_BFS;

import org.junit.Test;

import java.util.Arrays;

public class FloodFill733Test {

    @Test
    public void floodFill() {

        FloodFill733 floodFill733 = new FloodFill733();
        int[][] tmp = floodFill733.floodFill(
                new int[][]{{1,1,1}, {1,1,0},{1,0,1}}, 1,1,2
        );
        System.out.println(Arrays.toString(tmp[0]));
        System.out.println(Arrays.toString(tmp[1]));
        System.out.println(Arrays.toString(tmp[2]));
    }
}