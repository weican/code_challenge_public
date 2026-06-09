package LeetCode.ArrayAndString;

import java.util.Arrays;

public class RemoveDuplicatesFromSortedArray26 {
    /*
    Given a sorted array nums, remove the duplicates in-place such that each element appear only once and return the new length.

    Do not allocate extra space for another array, you must do this by modifying the input array in-place with O(1) extra memory.

    Example 1:

    Given nums = [1,1,2],

    Your function should return length = 2, with the first two elements of nums being 1 and 2 respectively.

    It doesn't matter what you leave beyond the returned length.
    Example 2:

    Given nums = [0,0,1,1,1,2,2,3,3,4],

    Your function should return length = 5, with the first five elements of nums being modified to 0, 1, 2, 3, and
    4 respectively.

    It doesn't matter what values are set beyond the returned length.


    Ans:
    Two pointers work in this question, we can iterate the array and
    if current value graters than last value then take it put into the front of the array

     */
    public int removeDuplicates(int[] nums) {
        int count = 1;  // Pointer A

        for(int num : nums) {  // Pointer B
            if(num > nums[count -1]) {
                nums[count++] = num;
            }
        }
        return count;
    }
/*
我们让慢指针 slow 走在后面，快指针 fast 走在前面探路，找到一个不重复的元素就赋值给 slow 并让 slow 前进一步。

这样，就保证了 nums[0..slow] 都是无重复的元素，当 fast 指针遍历完整个数组 nums 后，nums[0..slow] 就是整个数组去重之后的结果。
 */
    public int removeDuplicates1(int[] nums) {
        if(nums.length == 0) {
            return 0;
        }
        int slow = 0, fast = 0;
        while(fast <  nums.length) {
            if(nums[fast] != nums[slow]) {
                slow++;
                // 维护 nums[0..slow] 无重复
                nums[slow] = nums[fast];
            }
            fast++;
        }
        // 数组长度为索引 + 1
        return slow + 1;

    }
}
