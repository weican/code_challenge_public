package LeetCode.Overlap;

import org.junit.Test;

import static org.junit.Assert.*;

public class MergeIntervals56Test {

    @Test
    public void merge() {
        MergeIntervals56 mergeIntervals56 = new MergeIntervals56();
        int[][] data = new int[][] {{1,4}, {4,5}};

        int[][] res =  mergeIntervals56.merge(data);

        assertArrayEquals(new int[] {1,5}, res[0]);
    }

    @Test
    public void merge1() {
        MergeIntervals56 mergeIntervals56 = new MergeIntervals56();
        int[][] data = new int[][] {{1,4}, {4,5}};

        int[][] res =  mergeIntervals56.merge1(data);

        assertArrayEquals(new int[] {1,5}, res[0]);
    }
}