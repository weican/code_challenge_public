package LeetCode.Sort.QuickSort;

import LeetCode.Sort.QuickSort.KthLargestElementInAnArray215;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class KthLargestElementInAnArray215Test {

    KthLargestElementInAnArray215 kthLargest = new KthLargestElementInAnArray215();
    @Test
    public void findKthLargest() {


//        assertEquals(5,kthLargest.findKthLargest(new int[] {3,2,1,5,6,4}, 2));

//        assertEquals(4, kthLargest.findKthLargest(new int[] {3,2,3,1,2,4,5,5,6},4));
        assertEquals(3, kthLargest.findKthLargest(new int[] {3,1,2,4},2));

    }

    @Test
    public void findKthLargest2() {


        assertEquals(5,kthLargest.findKthLargest2(new int[] {3,2,1,5,6,4}, 2));

        assertEquals(4, kthLargest.findKthLargest2(new int[] {3,2,3,1,2,4,5,5,6},4));
        assertEquals(8, kthLargest.findKthLargest2(new int[] {1,3,5,5,7,8,9},2));
        assertEquals(5, kthLargest.findKthLargest2(new int[] { 5, 4, 3, 2, 1, 5, 4, 3, 2, 5, 4, 3, 5, 4, 5}, 2));

    }

    @Test
    public void findKthLargest3() {


        assertEquals(5,kthLargest.findKthLargest3(new int[] {3,2,1,5,6,4}, 2));

        assertEquals(4, kthLargest.findKthLargest3(new int[] {3,2,3,1,2,4,5,5,6},4));
        assertEquals(8, kthLargest.findKthLargest3(new int[] {1,3,5,5,7,8,9},2));
        assertEquals(5, kthLargest.findKthLargest3(new int[] { 5, 4, 3, 2, 1, 5, 4, 3, 2, 5, 4, 3, 5, 4, 5}, 2));

    }
}