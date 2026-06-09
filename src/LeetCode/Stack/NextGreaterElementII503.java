package LeetCode.Stack;

import java.util.Stack;

public class NextGreaterElementII503 {
    /*
    这个问题肯定还是要用单调栈的解题模板，但难点在于，比如输入是 [2,1,2,4,3]，对于最后一个元素 3，如何找到元素 4 作为下一个更大元素。

    对于这种需求，常用套路就是将数组长度翻倍：
    最简单的实现方式当然可以把这个双倍长度的数组构造出来，
    然后套用算法模板。但是，我们可以不用构造新数组，
    而是利用循环数组的技巧来模拟数组长度翻倍的效果。直接看代码吧：
     */
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Stack<Integer> s = new Stack<>();
        // 数组长度加倍模拟环形数组
        for(int i = 2 * n -1; i >= 0; i--) {
            // 索引 i 要求模，其他的和模板一样
            while(!s.isEmpty() && s.peek() <= nums[i%n]) {
                s.pop();
            }
            res[i%n] = s.isEmpty()? -1 : s.peek();
            s.push(nums[i%n]);

        }
        return res;
    }
}
