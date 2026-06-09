package LeetCode.ArrayAndString;

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.*;

public class SortColors75Test {

    @Test
    public void sortColors() {
        SortColors75 sortColors75 = new SortColors75();
        int[]  nums = new int[] {2,0,2,1,1,0};
        sortColors75.sortColors(nums);
        Assert.assertArrayEquals(new int[] {0,0,1,1,2,2}, nums);
    }
}