package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class RangeSumQuery2DImmutable304Test {

    @Test
    public void sumRegion() {
        int [][]matrix = new int[][] {
                {3, 0, 1, 4, 2},
                {5, 6, 3, 2, 1},
                {1, 2, 0, 1, 5},
                {4, 1, 0, 1, 7},
                {1, 0, 3, 0, 5}
        };
        RangeSumQuery2DImmutable304 rangeSumQuery2DImmutable304 = new RangeSumQuery2DImmutable304(matrix);

        assertEquals(8, rangeSumQuery2DImmutable304.sumRegion(2,1,4,3));
    }
}