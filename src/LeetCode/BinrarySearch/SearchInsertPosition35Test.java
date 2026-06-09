package LeetCode.BinrarySearch;

import org.junit.Test;

import static org.junit.Assert.*;

public class SearchInsertPosition35Test {

    @Test
    public void searchInsert() {
        SearchInsertPosition35 searchInsertPosition35 = new SearchInsertPosition35();
//        assertEquals( 1,searchInsertPosition35.searchInsert(new int[]{1,3,5,6},2));
        assertEquals( 0,searchInsertPosition35.searchInsert(new int[]{1,3},0));
    }
}