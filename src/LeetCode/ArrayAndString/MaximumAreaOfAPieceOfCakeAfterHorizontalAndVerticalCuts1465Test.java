package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts1465Test {

    @Test
    public void maxArea() {
        MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts1465 contest2 = new
                MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts1465();

//        assertEquals(4, contest2.maxArea2(5,4, new int[]{1,2,4}, new int[] {1,3}));
//        System.out.println(contest2.maxArea(5,4, new int[]{0,5}, new int[] {0,4}));

        assertEquals(3, contest2.maxArea2(2,7, new int[]{1}, new int[] {2,1,5}));

    }
}