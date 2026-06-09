package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class ContainsDuplicateII219Test {

    @Test
    public void containsNearbyDuplicate() {
        ContainsDuplicateII219 containsDuplicateII219 = new ContainsDuplicateII219();

//        assertEquals(true, containsDuplicateII219.containsNearbyDuplicate(new int[] {1,2,3,1}, 3));
        assertEquals(true, containsDuplicateII219.containsNearbyDuplicate(new int[] {99,99}, 2));
    }
}