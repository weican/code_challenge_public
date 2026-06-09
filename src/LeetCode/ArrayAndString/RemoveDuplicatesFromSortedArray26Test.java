package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class RemoveDuplicatesFromSortedArray26Test {

    @Test
    public void removeDuplicates() {
        RemoveDuplicatesFromSortedArray26 removeDuplicatesFromSortedArray26 = new RemoveDuplicatesFromSortedArray26();

        assertEquals(2, removeDuplicatesFromSortedArray26.removeDuplicates(new int[] {1,1,2}));
        assertEquals(5, removeDuplicatesFromSortedArray26.removeDuplicates(new int[] {0,0,1,1,1,2,2,3,3,4}));
    }

}