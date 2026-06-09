package LeetCode.Sort.QuickSort;

import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class QuickSortTest {

    @Test
    public void run() {

        QuickSort quickSort = new QuickSort();
        int[] res = quickSort.run(new int[]{6,4,1,2,5,3});
        System.out.println(Arrays.toString(res));
        assertArrayEquals(new int[] {1,2,3,4,5,6}, res);
    }

    @Test
    public void run2() {

        QuickSort quickSort = new QuickSort();
        int[] res = quickSort.run(new int[]{2,3,4});
        System.out.println(Arrays.toString(res));
        assertArrayEquals(new int[] {2,3,4}, res);
    }

    @Test
    public void run3() {

        QuickSort quickSort = new QuickSort();
        int[] res = quickSort.run(new int[]{2,1});
        System.out.println(Arrays.toString(res));
        assertArrayEquals(new int[] {1,2}, res);
    }
}