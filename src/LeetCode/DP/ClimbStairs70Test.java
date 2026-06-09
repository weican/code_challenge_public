package LeetCode.DP;

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.*;

public class ClimbStairs70Test {

    @Test
    public void climbStairs() {
        ClimbStairs70 climbStairs70 = new ClimbStairs70();

        Assert.assertEquals(2, climbStairs70.climbStairs(2));
        Assert.assertEquals(3, climbStairs70.climbStairs(3));
//        System.out.println(climbStairs70.climbStairs(40));
    }

    @Test
    public void climbStairsWithOutDP() {
        ClimbStairs70 climbStairs70 = new ClimbStairs70();

        Assert.assertEquals(3,climbStairs70.climbStairsWithOutDP(3));
    }
}