package LeetCode.BinrarySearch;

import org.junit.Test;

import static org.junit.Assert.*;

public class FindFirstandLastPositionofElementinSortedArray34Test {

    @Test
    public void searchRange() {
        FindFirstandLastPositionofElementinSortedArray34 find
                = new FindFirstandLastPositionofElementinSortedArray34();
        int[] ints = find.searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8);
        assertArrayEquals(new int[] {3,4}, ints);
    }
}