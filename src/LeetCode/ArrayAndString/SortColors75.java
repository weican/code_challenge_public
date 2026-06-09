package LeetCode.ArrayAndString;

public class SortColors75 {
    /*
    Given an array with n objects colored red, white or blue, sort them in-place so that objects of the same color are adjacent,
    with the colors in the order red, white and blue.

Here, we will use the integers 0, 1, and 2 to represent the color red, white, and blue respectively.

Note: You are not suppose to use the library's sort function for this problem.

Example:

Input: [2,0,2,1,1,0]
Output: [0,0,1,1,2,2]
Follow up:

A rather straight forward solution is a two-pass algorithm using counting sort.
First, iterate the array counting number of 0's, 1's, and 2's, then overwrite array with total number of 0's,
then 1's and followed by 2's.
Could you come up with a one-pass algorithm using only constant space?
     */
    /*
    We traverse the array and use two variables:

zeroIndex to indicate the index where we should put 0 at
twoIndex to indicate the index where we should put 2 at
If current element a[i] is 0, we swap a[i] and a[zeroIndex], if a[i] is 2, we swap a[i] and a[twoIndex],
 if a[i] is one, we do nothing and continue to process next element.
     */
    public void sortColors(int[] nums) {
        int left = 0, right = nums.length - 1, i = 0;
        while (i <= right) {
            if(nums[i] == 0) {
                swap(nums, left++, i++);
            } else if(nums[i] == 2) {
                swap(nums, right--, i);
            }
            else i++;
        }

    }
    void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

}
