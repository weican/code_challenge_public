package LeetCode.ArrayAndString;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate217 {
    /*
    Given an array of integers, find if the array contains any duplicates.

Your function should return true if any value appears at least twice in the array, and it should return false if every element is distinct.

Example 1:

Input: [1,2,3,1]
Output: true
Example 2:

Input: [1,2,3,4]
Output: false
Example 3:

Input: [1,1,1,3,3,4,3,2,4,2]
Output: true
Method A: sorted and compare the elements next to each other
     */
    public boolean containsDuplicate(int[] nums) {

        Arrays.sort(nums);

        for(int i = 1; i < nums.length; i++) {
            if(nums[i-1] == nums[i])
                return true;
        }
        return false;
    }

    /*
    Method B: HashSet to cache the visited elements.
     */
    public boolean containsDuplicate2(int[] nums) {

        Set<Integer> visited = new HashSet<>();
        for(int num : nums) {
            if(visited.contains(num))
                return true;
            visited.add(num);
        }

        return false;
    }
}
