package LeetCode.DP;

import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class UniquePath63Test {

    @Test
    public void uniquePathsWithObstacles() {

        int[][] arr = {{0,0,0}, {0,1,0},{0,0,0}};

        UniquePath63 uniquePath63 = new UniquePath63();

        assertEquals(2, uniquePath63.uniquePathsWithObstacles(arr));
        System.out.println(arr[2][2]);

    }
}