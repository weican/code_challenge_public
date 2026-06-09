package LeetCode.BackTracking;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Combinations77 {
    /*
        Given two integers n and k, return all possible combinations of k numbers out of 1 ... n.

        Example:

        Input: n = 4, k = 2
        Output:
        [
          [2,4],
          [3,4],
          [2,3],
          [1,2],
          [1,3],
          [1,4],
        ]
        基礎題， 我們使用recursion 進行backtracking, 並且list select stores past elements
     */

    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<List<Integer>>();
        List<Integer> select = new ArrayList<>();
        helper(n,k, 0, select, result);
        return result;
    }

    void helper(int n, int k, int pos, List<Integer> select, List<List<Integer>> result) {
        if(k == select.size()) {
            result.add(new ArrayList<>(select));
            return;
        }

        for(int i = pos; i < n; i++) {
            select.add(i + 1);
            helper(n,k,i + 1, select, result);
            select.remove(select.size() -1);
        }
    }


    List<List<Integer>> res = new LinkedList<>();

    LinkedList<Integer> track = new LinkedList<>();

    public List<List<Integer>> combine2(int n, int k) {
        backtrack(1, n, k);
        return res;
    }

    void backtrack(int start, int n, int k){
        if(k == track.size()) {
            // 遍历到了第 k 层，收集当前节点的值
            res.add(new LinkedList<>(track));
            return;
        }

        for (int i = start; i <= n; i++){
            track.addLast(i);
            // 通过 start 参数控制树枝的遍历，避免产生重复的子集
            backtrack(i + 1, n, k);
            track.removeLast();
        }


    }

}
