package LeetCode.BackTracking;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class SubSetsII90 {
    /*
    Given a collection of integers that might contain duplicates, nums, return all possible subsets (the power set).

    Note: The solution set must not contain duplicate subsets.

    Example:

    Input: [1,2,2]
    Output:
    [
      [2],
      [1],
      [1,2,2],
      [2,2],
      [1,2],
      []
    ]
    candidate set可能包含重复元素，而且要求solution set不能有重复解。
    [2,2] ->  [[], [2], [2, 2]]
    所以我們對於elements 進行排序， iterator 進行前後比較 nums[i] == nums[i-1] 則 skip it
     */
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        if(nums == null || nums.length == 0) return res;
        Arrays.sort(nums);
        helper(res, new ArrayList<>(), nums,0);
        return res;

    }

    void helper(List<List<Integer>> res, List<Integer> select, int[] nums, int index) {
        res.add(new ArrayList<>(select));

        for(int i = index; i < nums.length; i++) {
            if(i > index && nums[i] == nums[i-1]) { // skip the duplicate element, i> index 應該是阻止over flow
                continue;
            }
            select.add(nums[i]);
            helper(res,select, nums, i + 1); // goes to next recursion
            select.remove(select.size() -1);
        }
    }



    List<List<Integer>> res = new LinkedList<>();

    LinkedList<Integer> track = new LinkedList<>();
    public List<List<Integer>> subsetsWithDup1(int[] nums) {
        // 先排序，让相同的元素靠在一起
        Arrays.sort(nums);
        backtrack(nums, 0);
        return res;
    }

    void backtrack(int[] nums, int start) {
        // 前序位置，每个节点的值都是一个子集
        res.add(new LinkedList<>(track));

        for(int i = start; i < nums.length; i++) {
            // 剪枝逻辑，值相同的相邻树枝，只遍历第一条
            if(i > start && nums[i] == nums[i-1]) {
                continue;
            }

            track.addLast(nums[i]);
            backtrack(nums, i + 1);
            track.removeLast();


        }
    }
}
