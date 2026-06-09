package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class MoveZeroes283Test {


    @Test
    public void run() {
        MoveZeroes283 moveZeroes283 = new MoveZeroes283();
        int[] nums = new int[] {0,1,0,3,12};
        moveZeroes283.moveZeroes(nums);
        assertArrayEquals(new int[] {1,3,12,0,0}, nums);
    }

}