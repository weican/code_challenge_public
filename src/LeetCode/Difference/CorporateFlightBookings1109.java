package LeetCode.Difference;

/*
原理很简单，回想 diff 数组反推 nums 数组的过程，diff[i] += 3
意味着给 nums[i..] 所有的元素都加了 3，然后 diff[j+1] -= 3
又意味着对于 nums[j+1..] 所有元素再减 3，那综合起来，是不是就是对 nums[i..j] 中的所有元素都加 3 了？

只要花费 O(1) 的时间修改 diff 数组，就相当于给 nums 的整个区间做了修改。
多次修改 diff，然后通过 diff 数组反推，即可得到 nums 修改后的结果。
 */
public class CorporateFlightBookings1109 {

    public int[] corpFlightBookings(int[][] bookings, int n) {
        // nums 初始化为全 0
        int[] nums = new int[n];
        // 构造差分解法
        Difference difference = new Difference(nums);

        for(int[] booking : bookings) {
            // 注意转成数组索引要减一哦
            int i = booking[0] - 1;
            int j = booking[1] - 1;
            int val = booking[2];
            // 对区间 nums[i..j] 增加 val
            difference.increment(i, j, val);
        }
        // 返回最终的结果数组
        return difference.result();
    }


    class Difference{
        // nums 初始化为全 0
        int[] diff;

        public Difference(int[] nums) {
            diff = new int[nums.length];
            // 构造差分数组
            diff[0] = nums[0];
            for(int i = 1; i < nums.length; i++) {
                diff[i] = nums[i] - nums[i-1];
            }
        }
        /* 给闭区间 [i, j] 增加 val（可以是负数）*/
        public void increment(int i, int j, int val) {
            diff[i] += val;
            if(j + 1 < diff.length) {
                diff[j+1] -= val;
            }
        }

        public int[] result() {
            int[] res = new int[diff.length];
            // 根据差分数组构造结果数组
            res[0] = diff[0];
            for(int i = 1; i < diff.length; i++) {
                res[i] = res[i-1] + diff[i];
            }

            return  res;
        }

    }
}
