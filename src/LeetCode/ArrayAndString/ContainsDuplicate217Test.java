package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class ContainsDuplicate217Test {
        ContainsDuplicate217 containsDuplicate217 = new ContainsDuplicate217();

    @Test
    public void containsDuplicate() {
        assertEquals(true, containsDuplicate217.containsDuplicate(new int[] {1,1,1,3,3,4,3,2,4,2}));
    }

    @Test
    public void containsDuplicate2() {
        assertEquals(true, containsDuplicate217.containsDuplicate2(new int[] {1,1,1,3,3,4,3,2,4,2}));
    }
}