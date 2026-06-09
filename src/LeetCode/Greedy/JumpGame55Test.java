package LeetCode.Greedy;

import org.junit.Test;

import static org.junit.Assert.*;

public class JumpGame55Test {

    @Test
    public void canJump() {
        JumpGame55 jumpGame55 = new JumpGame55();
        assertEquals(true, jumpGame55.canJump(new int[] {2,3,1,1,4}));
        assertEquals(false, jumpGame55.canJump(new int[] {3,2,1,0,4}));
    }
}