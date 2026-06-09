package LeetCode.MergeSort;

import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class MergeSortTest {

    @Test
    public void mergeSort() {
        MergeSort mergeSort = new MergeSort();

        int[] array = new int[] {1,4,5,2,8,9};
        mergeSort.mergeSort(array, 0, array.length -1);
        System.out.println(Arrays.toString(array));
    }
}