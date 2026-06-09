package LeetCode.BinrarySearch;

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.*;

public class SearchA2DMatrix74Test {

    @Test
    public void searchMatrix() {
        SearchA2DMatrix74 searchA2DMatrix74 = new SearchA2DMatrix74();

        int[][] arr = {
                {1,3, 5},
                {7,11,13},
                {15,17,19}
        };

        Assert.assertEquals(true, searchA2DMatrix74.searchMatrix(arr, 5));
        Assert.assertEquals(false, searchA2DMatrix74.searchMatrix(arr, 2));


    }
}