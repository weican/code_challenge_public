package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class ContainsDuplicateIII220Test {

    @Test
    public void containsNearbyAlmostDuplicate() {
        ContainsDuplicateIII220 containsDuplicateIII220 = new ContainsDuplicateIII220();
        assertEquals(true, containsDuplicateIII220.containsNearbyAlmostDuplicate(new int[] {1,2,3,1}, 3, 0));
    }
}