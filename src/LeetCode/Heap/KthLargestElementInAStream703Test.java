package LeetCode.Heap;

import org.junit.Test;

import static org.junit.Assert.*;

public class KthLargestElementInAStream703Test {

    @Test
    public void add() {


        KthLargestElementInAStream703 obj = new KthLargestElementInAStream703(3, new int[] {4,5,8,2});
        int param_1 = obj.add(3);
        assertEquals(4, param_1);

    }
}