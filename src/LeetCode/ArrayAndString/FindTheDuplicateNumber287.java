package LeetCode.ArrayAndString;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FindTheDuplicateNumber287 {
    /*
    287. Find the Duplicate Number
    Given an array nums containing n + 1 integers where each integer is between 1 and n (inclusive),
    prove that at least one duplicate number must exist.
    Assume that there is only one duplicate number, find the duplicate one.
    Example 1:
    Input: [1,3,4,2,2]
    Output: 2
    Example 2:
    Input: [3,1,3,4,2]
    Output: 3
    Note:
    You must not modify the array (assume the array is read only).
    You must use only constant, O(1) extra space.
    Your runtime complexity should be less than O(n2).
    There is only one duplicate number in the array, but it could be repeated more than once.

     */
    /* time: O(NlogN), space: O(1) */
    public int findDuplicate(int[] nums) {

        Arrays.sort(nums);
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] == nums[i+1]) {
                return nums[i];

            }
        }
        return -1;
    }
    /* time: O(N), space: O(N) */
    public int findDuplicate2(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for(int num : nums) {
            if(set.contains(num))
                return num;
            set.add(num);
        }

        return -1;

    }

    //Method C: cycle/loop detection
    /* time: O(N), space: O(1) */
    public int findDuplicate3(int[] nums) {
        // Find the intersection point of the two runners.
        int tortoise = nums[0];
        int hare = nums[0];
        do {
            tortoise = nums[tortoise]; //1 step
            hare = nums[nums[hare]]; //2 step
        }
        while(tortoise != hare);

        // Find the "entrance" to the cycle.
        int ptr1 = nums[0];
        int ptr2 = tortoise;
        while (ptr1 != ptr2) {
            ptr1 = nums[ptr1];
            ptr2 = nums[ptr2];
        }

        return ptr1;
    }

}
