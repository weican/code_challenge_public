package LeetCode.Difference;

public class CarPooling1094 {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] nums = new int[1001];
        Difference difference = new Difference(nums);

        for (int[] trip : trips) {
            int val = trip[0];
            int from = trip[1];
            int to = trip[2] - 1;
            difference.increment(from, to, val);
        }
        int[] res = difference.result();
        for (int i = 0; i < res.length; i++) {
            if (capacity < res[i]) {
                return false;
            }
        }

        return true;
    }

    class Difference {
        int[] diff;
        /* 输入一个初始数组，区间操作将在这个数组上进行 */
        public Difference(int[] nums) {
            diff = new int[nums.length];
            diff[0] = nums[0];
            // 根据初始数组构造差分数组
            for (int i = 1; i < nums.length; i++) {
                diff[i] = nums[i] - nums[i - 1];
            }
        }

        public void increment(int i, int j, int val) {
            diff[i] += val;
            if (j + 1 < diff.length) {
                diff[j + 1] -= val;
            }

        }

        public int[] result() {
            int[] res = new int[diff.length];
            res[0] = diff[0];
            for (int i = 1; i < diff.length; i++) {
                res[i] = res[i - 1] + diff[i];
            }
            return res;
        }

    }
}
