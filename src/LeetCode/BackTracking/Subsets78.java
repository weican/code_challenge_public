package LeetCode.BackTracking;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Subsets78 {
    /*
    Given a set of distinct integers, nums, return all possible subsets (the power set).

Note: The solution set must not contain duplicate subsets.

Example:

Input: nums = [1,2,3]
Output:
[
  [3],
  [1],
  [2],
  [1,2,3],
  [1,3],
  [2,3],
  [1,2],
  []
]
     */
    /*
    每進入一層就把上一層的list 帶入，一起放到add, start + 1
    return 之後 path remove 上一個
    [[],
    [1],
    [1, 2],
    [1, 2, 3],
    [1, 3],
    [2],
    [2, 3],
    [3]]
     */
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> path = new ArrayList<>();
        ans.add(new ArrayList<>(path));  // add []
        if (nums == null || nums.length == 0) {
            return ans;
        }
        int start = 0;
        helper(ans, path, start, nums);

        return ans;
    }

    private void helper(List<List<Integer>> ans, List<Integer> path, int start, int[] nums) {
        if (start == nums.length) {
            return;
        }

        for (int i = start; i < nums.length; i++) {
            path.add(nums[i]);  // add current position
            ans.add(new ArrayList<>(path));
            helper(ans, path, i + 1, nums);  //move to next position and carry all of nums
            path.remove(path.size() - 1);   // pop last element
        }

    }

    List<List<Integer>> res = new LinkedList<>();
    // 记录回溯算法的递归路径
    LinkedList<Integer> track = new LinkedList<>();

    public List<List<Integer>> subsets2(int[] nums) {

        backtracking(nums, 0);
        return res;
    }
    // 回溯算法核心函数，遍历子集问题的回溯树
    void backtracking(int[] nums, Integer start) {
        // 前序位置，每个节点的值都是一个子集
        res.add(new LinkedList<>(track));

        // 回溯算法标准框架
        for(int i = start; i < nums.length; i++) {
            // select next
            track.addLast(nums[i]);
            // 通过 start 参数控制树枝的遍历，避免产生重复的子集
            backtracking(nums, i+1);
            // withdraw select
            track.removeLast();
        }
    }

}
