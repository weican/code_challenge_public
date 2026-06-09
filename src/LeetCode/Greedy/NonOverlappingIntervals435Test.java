package LeetCode.Greedy;

import org.junit.Test;

import static org.junit.Assert.*;

public class NonOverlappingIntervals435Test {

    @Test
    public void eraseOverlapIntervals() {
        NonOverlappingIntervals435 nonOverlappingIntervals435 = new NonOverlappingIntervals435();

       assertEquals(1, nonOverlappingIntervals435.eraseOverlapIntervals(new int[][] {{1,2},{2,3},{3,4},{1,3}}));
       assertEquals(2, nonOverlappingIntervals435.eraseOverlapIntervals(new int[][] {{1,100},{11,22},{1,11},{2,12}}));

    }
}