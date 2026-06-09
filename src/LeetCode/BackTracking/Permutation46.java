package LeetCode.BackTracking;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Permutation46 {

    /*
    Given a collection of distinct integers, return all possible permutations.

        Example:

        Input: [1,2,3]
        Output:
        [
          [1,2,3],
          [1,3,2],
          [2,1,3],
          [2,3,1],
          [3,1,2],
          [3,2,1]
        ]

        Ans:
        首先看 permutations 这个问题，是求一个数组的全排列，思路就是将数组当做一个池子，第一次取出一个数，
        然后在池子里剩下的数中再任意取一个数此时组成两个数，然后再在池子中剩下的数里取数，直到无数可取，即取完一次，形成一个排列。
     */

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        List<Integer> select = new ArrayList<>();
        helper(select, nums, 0, res);

        return res;
}
    //s代表已取出的数，nums则是有所有数的池子，pos代表要取第几个位置的数
    private void helper(List<Integer> select, int[] nums, int pos, List<List<Integer>> res) {
        //跳出条件是已取了池子里所有的数，完成一次排列
        if(pos == nums.length) {
            res.add(new ArrayList<>(select));
            System.out.println(res);
            return;
        }

        for(int num : nums) {
            //取过的数不再取
            if(select.contains(num)) {
                continue;
            }
            select.add(num);
            helper(select, nums, pos+1, res);
            //重要！！遍历过此节点后，要回溯到上一步，因此要把加入到结果中的此点去除掉！
            select.remove(select.size() -1);
        }

    }


    List<List<Integer>> res= new LinkedList<>();
    public List<List<Integer>> permute2(int[] nums) {
        boolean[] used = new boolean[nums.length];
        LinkedList<Integer> track = new LinkedList<>();
        bakctrack(nums, track, used);
        return res;
    }
    // 路径：记录在 track 中
    // 选择列表：nums 中不存在于 track 的那些元素（used[i] 为 false）
    // 结束条件：nums 中的元素全都在 track 中出现
    void bakctrack(int[] nums, LinkedList<Integer> track, boolean[] used) {
        // 触发结束条件
        if(track.size() == nums.length) {
            res.add(new LinkedList<>(track));
            return;
        }

        for(int i = 0; i < nums.length; i++) {
            // 排除不合法的选择
            if(used[i]) {
                // nums[i] 已经在 track 中，跳过
                continue;
            }
            used[i] = true;
            // 做选择
            track.add(nums[i]);
            // next
            bakctrack(nums, track, used);
            track.removeLast();
            // 取消选择
            used[i] = false;
        }
    }
}
