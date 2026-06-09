package LeetCode.DP;

import org.junit.Test;

import static org.junit.Assert.*;

public class HouseRobberII213Test {

    @Test
    public void rob() {
        HouseRobberII213 houseRobberII213 = new HouseRobberII213();

//        assertEquals(3, houseRobberII213.rob(new int[] {2,3,2}));
        assertEquals(4, houseRobberII213.rob(new int[] {1,2,3,1}));
    }
}