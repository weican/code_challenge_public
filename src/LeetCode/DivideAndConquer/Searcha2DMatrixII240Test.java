package LeetCode.DivideAndConquer;

import org.junit.Assert;
import org.junit.Test;

public class Searcha2DMatrixII240Test {

    @Test
    public void searchMatrix() {
        Searcha2DMatrixII240 searcha2DMatrixII240 = new Searcha2DMatrixII240();
        int[][] arr = {
                {1,4,7},
                {2,5,8},
                {3,6,9}
        };

        Assert.assertEquals(true, searcha2DMatrixII240.searchMatrix(arr, 5));
    }
}