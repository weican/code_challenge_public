package LeetCode.ArrayAndString;

import java.util.Arrays;

public class MoveZeroes283 {
    /*
    Given an array nums, write a function to move all 0's to the end of it while maintaining the relative order of the non-zero elements.

Example:

Input: [0,1,0,3,12]
Output: [1,3,12,0,0]
Note:

You must do this in-place without making a copy of the array.
Minimize the total number of operations.

two points is worked in this question

 lr
[0, 1, 0, 3, 12]
 l  r
[1, 0, 0, 3, 12]   switch if r > 0
    l  r
[1, 0, 0, 3, 12]
    l     r
[1, 3, 0, 0, 12]   switch if r > 0
[1, 3, 12, 0, 0]

     */
    public void moveZeroes(int[] nums) {

        int left = 0;
        for (int right = 0; right <nums.length; right++) {

            if(nums[right] != 0) {
                int tmp = nums[left];
                nums[left] = nums[right];
                nums[right] = tmp;
                left++;
            }

            System.out.println(Arrays.toString(nums));


        }

    }
}

