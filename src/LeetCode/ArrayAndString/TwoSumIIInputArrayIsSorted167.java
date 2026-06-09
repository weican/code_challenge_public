package LeetCode.ArrayAndString;

public class TwoSumIIInputArrayIsSorted167 {
    public int[] twoSum(int[] numbers, int target) {
        // 一左一右两个指针相向而行
        int left = 0, right = numbers.length-1;

        while(left < right) {
            int sum = numbers[left] + numbers[right];
            if(sum == target) {
                // 题目要求的索引是从 1 开始的
                return new int[]{left + 1, right + 1};
            }else if(sum < target) {
                left++; // 让 sum 大一点
            } else {
                right--; // 让 sum 小一点
            }

        }
        return new int[] {-1,-1};
    }
}
