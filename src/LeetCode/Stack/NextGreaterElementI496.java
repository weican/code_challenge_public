package LeetCode.Stack;

import java.util.HashMap;
import java.util.Stack;

public class NextGreaterElementI496 {

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] greater = nextGreaterElement(nums2);

        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums2.length; i++) {
            map.put(nums2[i], greater[i]);
        }

        int[] res = new int[nums1.length];
        for(int i = 0; i < nums1.length; i++) {
            res[i] = map.get(nums1[i]);
        }

        return  res;
    }

    /*
    我们维护这样一个单调递减的stack，stack内部存的是原数组的每个index。
    每当我们遇到一个比当前栈顶所对应的数（就是input[monoStack.top()]）
    大的数的时候，我们就遇到了一个“大数“。这个”大数“比它之前多少个数大我们不知道
    ，但是至少比当前栈顶所对应的数大。我们弹出栈内所有对应数比这个数小的栈内元素
    ，并更新它们在返回数组中对应位置的值。因为这个栈本身的单调性，
    当我们栈顶元素所对应的数比这个元素大的时候，我们可以保证，
    栈内所有元素都比这个元素大。对于每一个元素，当它出栈的时候，
    说明它遇到了自己的next greater element，
    我们也就要更新return数组中的对应位置的值。如果一个元素一直不曾出栈，
    那么说明不存在next greater element，我们也就不用更新return数组了。
     */
    int[] nextGreaterElement(int[]  nums) {
        int n = nums.length;
        // 存放答案的数组
        int[] res = new int[n];
        Stack<Integer> s = new Stack<>();
        // 倒着往栈里放
        for(int i = n -1; i >= 0; i--) {
            // 判定个子高矮
            while(!s.isEmpty() && s.peek() <= nums[i]) {
                // 矮个起开，反正也被挡着了。。。
                s.pop();
            }
            // nums[i] 身后的下一个更大元素
            res[i] = s.isEmpty()? -1: s.peek();
            s.push(nums[i]);
        }
        return res;



    }
}
