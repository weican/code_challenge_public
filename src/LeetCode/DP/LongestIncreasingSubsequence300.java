package LeetCode.DP;

import java.util.Arrays;

public class LongestIncreasingSubsequence300 {
    /*
    Given an unsorted array of integers, find the length of longest increasing subsequence.

Example:

Input: [10,9,2,5,3,7,101,18]
Output: 4
Explanation: The longest increasing subsequence is [2,3,7,101], therefore the length is 4.
Note:

There may be more than one LIS combination, it is only necessary for you to return the length.
Your algorithm should run in O(n2) complexity.
Follow up: Could you improve it to O(n log n) time complexity?
     */
    /*
    T=O(n2)|M=O(n)

建立一个大小与 nums 长度相等的数组 maxLens，用于记录每个 nums 最长长度，即 maxLens[i] 表示nums
第 0 个到第 i 个元素中以 nums[i]为最大值的最长子序列长度（注意序列的最后一个值为 nums[i]）：
     */
    /*
    DP soluction:
https://www.youtube.com/watch?v=fV-TF4OvZpk
  j    i
10, 9,  2, 5, 3, 7, 101, 18
1    1   1  2  2  3   4   4     <- dp array

     */
    public int lengthOfLIS(int[] nums) {

        int[] maxLens = new int[nums.length];

        int maxLen = 0;

        for(int i = 0; i < nums.length; i++) {
            for(int j = 0; j < i; j++) {
                if(nums[i] > nums[j])
                    //maxLens[j] + 1 , maxLens[j]現在的 i > j 數量+1
                    maxLens[i] = Math.max(maxLens[j] + 1, maxLens[i]);

            }
            maxLen = Math.max(maxLen, maxLens[i] + 1);
        }
        System.out.println(Arrays.toString(maxLens));
        System.out.println(maxLen);
        return maxLen;
    }


    //https://www.bilibili.com/video/BV1C64y1i7RC/
    public int lengthOfLIS3(int[] nums) {

        int[] dp = new int[nums.length];
        // base case：dp 数组全都初始化为 1
        // 因為 dp[1] 也是1種
        Arrays.fill(dp, 1);
        for(int i = 0; i < nums.length; i++) {
            for(int j = 0; j < i; j++) {
                if(nums[i] > nums[j]) {
                    dp[i] = Math.max(dp[i], dp[j]+1); // 把自己加入到最後子序列  +1
                }
            }
        }
        int res = 0;
        for(int i = 0; i < dp.length; i++) {
            res = Math.max(res, dp[i]);
        }
        return res;
    }
/*
二分查找|T=O(nlogn)|M=O(n)

如果需要将时间复杂度降为O(nlogn)，那么我们需要建立一个 maxLens 数组，这个数组和上一种思路的数组不同。
上一种思路 maxLens[i] 的值代表 nums 中第0个到第 i 个元素以 nums[i] 为最大值的最大递增序列长度。而这种思路的 maxLens[i]
代表 nums 中第0个到第 i  个元素最大长度为 i 的最小值是多少（注意最小值是 nums数组中的某个数）：
————————————————
版权声明：本文为CSDN博主「Code_Granker」的原创文章，遵循 CC 4.0 BY-SA 版权协议，转载请附上原文出处链接及本声明。
原文链接：https://blog.csdn.net/happyaaaaaaaaaaa/article/details/51568462

https://www.cnblogs.com/grandyang/p/4938187.html
 */
    public int lengthOfLIS2(int[] nums) {
        int[] maxLens = new int[nums.length+1];

        int maxLen = 0;

        for(int num : nums) {
            int len = binarySearch(num, maxLen, maxLens);
            maxLen = Math.max(len, maxLen);
            maxLens[len] = num;
        }
        System.out.println(Arrays.toString(maxLens));
        System.out.println(maxLen);
        return maxLen;
    }

    private int binarySearch(int num, int maxLen, int[] maxLens) {
        int left = 1, right = maxLen;
        while (left <= right) {
            int mid = left + (right-left) / 2;
            if(maxLens[mid] < num)
                left = mid + 1;
            else right = mid -1;
        }

        return left;
    }
}
