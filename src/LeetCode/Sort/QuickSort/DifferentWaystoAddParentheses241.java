package LeetCode.Sort.QuickSort;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class DifferentWaystoAddParentheses241 {
    public List<Integer> diffWaysToCompute(String expression) {
        //因為遞迴的關係，最上面一組的res, 不會被消除，他會保留所有的計算結果
        List<Integer> res = new LinkedList<>();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            // 扫描算式 input 中的运算符
            if (c == '+' || c == '-' || c == '*') {
                /****** 分 ******/
                // 以运算符为中心，分割成两个字符串，分别递归计算
                List<Integer> left =
                        diffWaysToCompute(expression.substring(0, i));
                List<Integer> right =
                        diffWaysToCompute(expression.substring(i + 1, expression.length()));
                /****** 治 ******/
                // 通过子问题的结果，合成原问题的结果
                for (int a : left) {
                    for (int b : right) {
                        if (c == '+') {
                            res.add(a + b);
                        } else if (c == '-') {
                            res.add(a - b);
                        } else if (c == '*') {
                            res.add(a * b);
                        }
                        System.out.println(String.valueOf(a) + c + String.valueOf(b) + "=" + res);
                    }
                }
            }

        }
        // base case
        // 如果 res 为空，说明算式是一个数字，没有运算符
        if (res.isEmpty()) {
            res.add(Integer.valueOf(expression));
        }


        return res;
    }
}
