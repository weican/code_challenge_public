package LeetCode.ArrayAndString;

public class ContainerWithMostWater11 {

    public int maxArea(int[] height) {
        int l = 0;
        int r = height.length-1;
        int res = 0;

        while(l < r) {
            // [left, right] 之间的矩形面积
            int cur_area = Math.min(height[r], height[l]) * (r - l);
            res = Math.max(res, cur_area);
            // 双指针技巧，移动较低的一边
            if (height[l] < height[r]) {
                l++;
            } else {
                r--;
            }

        }
        return  res;
    }
}
