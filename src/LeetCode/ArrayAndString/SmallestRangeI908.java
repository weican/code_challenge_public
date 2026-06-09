package LeetCode.ArrayAndString;

public class SmallestRangeI908 {

    public int smallestRangeI(int[] nums, int k) {
        int max = nums[0];
        int min = nums[0];


        for(int n : nums) {
            max = Math.max(max, n);
            min = Math.min(min, n);

        }
        return (max-k) < (min+k)? 0: (max-k) - (min+k);

    }
}
