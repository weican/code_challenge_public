package LeetCode.DP;

import java.util.Arrays;

public class MaximumSubarray53 {
    /*
    Given an integer array nums, find the contiguous subarray (containing at least one number) which has the largest sum
    and return its sum.

Example:

Input: [-2,1,-3,4,-1,2,1,-5,4],
Output: 6
Explanation: [4,-1,2,1] has the largest sum = 6.
Follow up:

If you have figured out the O(n) solution, try coding another solution using the divide and conquer approach,
which is more subtle.

ANS:
This is a dynamic programming problem.

Let dp[i] represent the maximum subarray that starts somewhere before i, and ends at i.

Base case:

dp[0] = A[0]
Recursive case:
dp[i] = Math.max(dp[i - 1] + A[i], A[i])

Example
input array: [1, 0, -5, 3]
Following our algorithm, we will get:
dp array: [1, 1, -4, 3]

and our solution will be the largest value in the dp array

本题为最优解问题，可利用动态规划思路求解。从头到尾遍历每一个数组元素，並且比較前面的和以及現在的value，比較大的就放入dp
然後再比較maxSum

Time/Space Complexity
Time Complexity: O(n)
Space Complexity: O(n)

我們也可以用分治法:
https://leetcode.com/problems/maximum-subarray/discuss/20225/My-Divide-and-Conquer-Solution-in-Java-under-instruction-of-CLRS(O(nlogn))
     */
    public int maxSubArray(int[] nums) {

        if(nums.length == 0 || nums == null)
            return 0;

        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            dp[i] = Math.max(dp[i-1] + nums[i], nums[i]);
            maxSum = Math.max(maxSum, dp[i]);

        }

        return maxSum;

    }

    public int maxSubArray3(int[] nums) {

        /*

        -2  1 -3 4 -1 2 1 -5 4
    sum -2  1 -2 4  3 5 6  1 5


        */

        int sum = 0;
        int max = Integer.MIN_VALUE;

        if(nums == null || nums.length == 0)
            return 0;

        if(nums.length == 1) return nums[0];


        for(int i = 0; i < nums.length; i++) {

            if(sum > 0)
                sum += nums[i];
            else sum = nums[i];     // sum < 0 則重新計算

            max = Math.max(sum, max);


        }


        return max;

    }

    /*
    Notice that dp[i] only depends on dp[i-1].
    So instead of storing all the results in the dp array, we can just save the previous value.
     */
    public int maxSubArray2(int[] nums) {
        if(nums.length == 0 || nums == null)
            return 0;

        int maxSum = nums[0];
        int maxEndingHere = nums[0];

        for(int i = 1; i < nums.length; i++) {
            maxEndingHere = Math.max(maxEndingHere + nums[i], nums[i]);
            maxSum = Math.max(maxEndingHere, maxSum);

        }

        return maxSum;

    }
}
