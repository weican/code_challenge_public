package LeetCode.ArrayAndString;

public class SortArrayByParityII922 {
    public int[] sortArrayByParityII(int[] nums) {
        int slow = 0;
        int fast = 1;
        int len = nums.length;

        while(slow < len && fast < len) {
            while(slow < len && nums[slow] % 2== 0) {
                slow +=2;
            }
            while(fast < len && nums[fast] % 2 == 1) {
                fast +=2;
            }

            if(slow < len && fast < len) {
                swap(nums, slow, fast);
            }
        }

        return nums;
    }

    void swap(int[] nums, int a, int b) {
        int tmp = nums[a];
        nums[a] = nums[b];
        nums[b] = tmp;
    }
}
