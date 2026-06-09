package LeetCode.Greedy;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.stream.Collectors;

public class RemoveKDigits402 {
    public String removeKdigits(String num, int k) {
        /*
        思路：其基本思想是利用栈尽量维持一个递增的序列，也就是说将字符串中字符依次入栈，如果当前字符串比栈顶元素小，并且还可以继续删除元素，
        那么就将栈顶元素删掉，这样可以保证将当前元素加进去一定可以得到一个较小的序列．也可以算是一个贪心思想．
        最后我们只取前len-k个元素构成一个序列即可，如果这样得到的是一个空串那就手动返回０．还有一个需要注意的是字符串首字符不为０

        這個解法是最慢的，需要把stack 改成array
         */
        //corner case
        if(k==num.length())
            return "0";
        Deque<Character> stack  = new ArrayDeque<>();

        //whenever meet a digit which is less than the previous digit, discard the previous one
        for(int i=0; i < num.length(); i++) {
            while(k>0 && !stack.isEmpty() && stack.peek() > num.charAt(i)) {
                stack.pop();
                k--;
            }
            stack.push(num.charAt(i));
        }

        // corner case like "1111"
        while(k > 0) {
            stack.pop();
            k--;
        }
        StringBuilder sb = new StringBuilder();
        stack.stream().forEach(s ->  sb.append(s));
        sb.reverse();
        while (sb.length() > 1 && sb.charAt(0) == '0')
            sb.deleteCharAt(0);

        return  sb.toString();

    }
}
