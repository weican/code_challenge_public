package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class HouseRobber198Test {

    HouseRobber198 houseRobber198 = new HouseRobber198();
    @Test
    public void rob() {


        assertEquals(4, houseRobber198.rob(new int[]{1,2,3,1}));
    }
    @Test
    public void rob2() {
        assertEquals(4, houseRobber198.rob2(new int[]{1,2,3,1}));
    }
}