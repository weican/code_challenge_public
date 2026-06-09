package LeetCode.DP;

import java.util.Arrays;

public class HouseRobberII213 {
    /*
    You are a professional robber planning to rob houses along a street. Each house has a certain amount of money stashed.
    All houses at this place are arranged in a circle. That means the first house is the neighbor of the last one. Meanwhile,
    adjacent houses have security system connected and it will automatically contact the police if two adjacent houses
    were broken into on the same night.

Given a list of non-negative integers representing the amount of money of each house,
determine the maximum amount of money you can rob tonight without alerting the police.

Example 1:

Input: [2,3,2]
Output: 3
Explanation: You cannot rob house 1 (money = 2) and then rob house 3 (money = 2),
             because they are adjacent houses.
Example 2:

Input: [1,2,3,1]
Output: 4
Explanation: Rob house 1 (money = 1) and then rob house 3 (money = 3).
             Total amount you can rob = 1 + 3 = 4.
     */
    public int rob(int[] nums) {
        if(nums.length == 0)
            return 0;
        if(nums.length < 2)
            return nums[0];

        int[] firstHouse = new int[nums.length + 1];
        int[] secondHouse = new int[nums.length + 1];

        firstHouse[0] = 0;
        firstHouse[1] = nums[0];
        secondHouse[0] = 0;
        secondHouse[1] = 0;

        for (int i = 2; i <= nums.length; i++) {
            firstHouse[i] = Math.max(firstHouse[i-1], firstHouse[i-2] + nums[i-1]);
            secondHouse[i] = Math.max(secondHouse[i-1], secondHouse[i-2] + nums[i-1]);
            System.out.println("first: " +  Arrays.toString(firstHouse));
            System.out.println("second:" + Arrays.toString(secondHouse));
        }

        return Math.max(firstHouse[nums.length -1], secondHouse[nums.length]);
    }
}
