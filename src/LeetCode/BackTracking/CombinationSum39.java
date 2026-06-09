package LeetCode.BackTracking;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class CombinationSum39 {
    /*
        Given a set of candidate numbers (candidates) (without duplicates) and a target number (target),
        find all unique combinations in candidates where the candidate numbers sums to target.

        The same repeated number may be chosen from candidates unlimited number of times.

        Note:

        All numbers (including target) will be positive integers.
        The solution set must not contain duplicate combinations.
        Example 1:

        Input: candidates = [2,3,6,7], target = 7,
        A solution set is:
        [
          [7],
          [2,2,3]
        ]
        Example 2:

        Input: candidates = [2,3,5], target = 8,
        A solution set is:
        [
          [2,2,2,2],
          [2,3,3],
          [3,5]
        ]

        We can use backtracking in this question, so it has a list to store a past number of elements.
        and target - candidate[i] when it goes to next recursion

     */
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        if(candidates == null || candidates.length == 0) return  res;
        helper(res,new ArrayList<>(), candidates, target,0);
        return res;

    }

    void helper(List<List<Integer>> res, List<Integer> select,int[] candidates, int target, int start) {
        if( target < 0) return;
        if(target == 0) {  // target is matched with candidates
            res.add(new ArrayList<>(select)); //store current candidates
            System.out.println(res);
            return;
        }
        for(int i = start; i < candidates.length; i++) {
            select.add(candidates[i]);   // store current candidate
            helper(res, select, candidates, target - candidates[i], i);  // target - candidate and goes to next recursion fun
            select.remove(select.size()-1);
        }
    }


    List<List<Integer>> res = new LinkedList<>();

    LinkedList<Integer> track = new LinkedList<>();
    int trackSum = 0;
    public List<List<Integer>> combinationSum1(int[] candidates, int target) {
        if (candidates.length == 0) { return res; }
        backTrack(candidates, 0, target);
        return res;
    }

    void backTrack(int nums[], int start, int target) {
        // base case，找到目标和，记录结果
        if(trackSum == target) {
            res.add(new LinkedList<>(track));
            return;
        }
        // base case，超过目标和，停止向下遍历
        if(trackSum >  target) {
            return;
        }

        for(int i = start; i < nums.length; i++) {
            // 选择 nums[i]
            trackSum += nums[i];
            track.addLast(nums[i]);
            // 同一元素可重复使用，注意参数
            backTrack(nums, i, target);
            // 撤销选择 nums[i]
            trackSum -= nums[i];
            track.removeLast();

        }


    }
}
