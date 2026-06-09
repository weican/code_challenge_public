package LeetCode.Sort;

import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class SortColors79Test {

    @Test
    public void sortColors() {
        SortColors75 sortColors75 = new SortColors75();

        int[] arr = new int[] {2,0,2,1,1,0};
        sortColors75.sortColors(arr);
        assertArrayEquals(new int[] {0,0,1,1,2,2}, arr);

        arr = new int[] {2,0,2,1,1,0};
        sortColors75.sortColors2(arr);
        assertArrayEquals(new int[] {0,0,1,1,2,2}, arr);
    }
}