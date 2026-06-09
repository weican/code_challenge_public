package LeetCode.Queue;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class SlidingWindowMaximum239 {

    public int[] maxSlidingWindow(int[] nums, int k) {
        MonotonicQueue window = new MonotonicQueue();
        List<Integer> res = new ArrayList<>();

        for(int i = 0; i < nums.length; i++) {
            if(i < k -1) {
                //先填满窗口的前 k - 1
                window.push(nums[i]);
            }
            else {
                // 窗口向前滑动，加入新数字
                window.push(nums[i]);
                // 记录当前窗口的最大值
                res.add(window.max());
                // 移出旧数字
                window.pop(nums[i - k + 1]);
            }
        }
        // 需要转成 int[] 数组再返回
        int[] arr = new int[res.size()];
        for (int i = 0; i < res.size(); i++) {
            arr[i] = res.get(i);
        }
        return arr;

    }

    class MonotonicQueue {
        // 双链表，支持头部和尾部增删元素
        // 维护其中的元素自尾部到头部单调递增
        LinkedList<Integer> q = new LinkedList<>();
        public void push(int n) {
            // 将小于 n 的元素全部删除
            while (!q.isEmpty() && q.getLast() < n) {
                q.pollLast();
            }
            // 然后将 n 加入尾部
            q.addLast(n);
        }
        public int max() {
            return q.getFirst();
        }
        public void pop(int n) {
            // 判断 data.getFirst() == n，
            // 是因为我们想删除的队头元素 n 可能已经被「压扁」了，可能已经不存在了
            if(n == q.getFirst()) {
                q.pollFirst();
            }
        }
    }
}
