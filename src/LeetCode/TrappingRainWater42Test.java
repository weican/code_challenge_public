package LeetCode;

import org.junit.Test;

import static org.junit.Assert.*;

public class TrappingRainWater42Test {

    @Test
    public void trap() {
        TrappingRainWater42 trappingRainWater42 = new TrappingRainWater42();
        int res = trappingRainWater42.trap2(new int[]{ 4,1,5});
        System.out.println(res);
    }
}