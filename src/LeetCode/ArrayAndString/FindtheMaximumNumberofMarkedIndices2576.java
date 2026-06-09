package LeetCode.ArrayAndString;

import java.util.Arrays;

public class FindtheMaximumNumberofMarkedIndices2576 {
    // https://www.youtube.com/live/lO7HAZUBzok?feature=share
    public int maxNumOfMarkedIndices(int[] nums) {

        Arrays.sort(nums);
        int n = nums.length;
        int count =0;

        int j = n/2;
        for(int i = 0; i < n/2; i++) {
            while (j < n && nums[j] < nums[i]*2) {
                j++;
            }
            if(j < n) {
                count+=2; //mark those 2 items
                j++; // next item
            }
        }
        return count;
    }
}
