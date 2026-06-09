package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class RemoveElement27Test {

    @Test
    public void removeElement() {
        RemoveElement27 removeElement27 = new RemoveElement27();

        assertEquals(2, removeElement27.removeElement(new int[] {3,2,2,3}, 3));
    }

    @Test
    public void removeElement1() {
        RemoveElement27 removeElement27 = new RemoveElement27();

        assertEquals(2, removeElement27.removeElement1(new int[] {3,2,2,3}, 3));
    }
}