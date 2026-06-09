package LeetCode.Stack;

import java.util.Stack;

public class DailyTemperatures739 {

    public int[] dailyTemperatures(int[] temperatures) {
        int[] res = new int[temperatures.length];
        // 这里放元素索引，而不是元素
        Stack<Integer> s = new Stack<>();
        /* 单调栈模板 */
        for(int i = temperatures.length -1; i >= 0; i--) {
            while(!s.isEmpty() && temperatures[s.peek()] <= temperatures[i]) {
                s.pop();
            }
            // 得到索引间距
            res[i] = s.isEmpty()? 0: (s.peek() - i);
            // 将索引入栈，而不是元素
            s.push(i);

        }

        return res;

    }
}
