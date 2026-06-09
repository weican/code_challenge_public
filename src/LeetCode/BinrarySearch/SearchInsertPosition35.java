package LeetCode.BinrarySearch;

public class SearchInsertPosition35 {
    // 2
    public int searchInsert(int[] nums, int target) {
        int left = 0;
        int right = nums.length;
        int mid = 0;
        while(left < right) {

            mid = left +  (right - left) / 2;
            if(nums[mid] == target)
                return mid;
            else if(nums[mid] > target) {
                right = mid;
            } else {
                left = mid + 1;  // important
            }

        }

        return left;  // important left
    }
}
