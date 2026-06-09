package LeetCode.Sort.QuickSort;

import org.junit.Test;

import static org.junit.Assert.*;

public class MergeSortedArray88Test {

    @Test
    public void merge() {
        MergeSortedArray88 mergeSortedArray88 = new MergeSortedArray88();

        int[] tmp = new int[] {1,2,3,0,0,0};
        mergeSortedArray88.merge(tmp, 3, new int[] {2,5,6},3);

        assertArrayEquals(new int[] {1,2,2,3,5,6}, tmp);

        tmp = new int[] {0};
        mergeSortedArray88.merge(tmp, 0, new int[] {1},1);
        assertArrayEquals(new int[] {1}, tmp);


    }
}