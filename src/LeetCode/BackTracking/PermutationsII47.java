package LeetCode.BackTracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class PermutationsII47 {
    /*
    Given a collection of numbers that might contain duplicates, return all possible unique permutations.

Example:

Input: [1,1,2]
Output:
[
  [1,1,2],
  [1,2,1],
  [2,1,1]
]
     */
    /*
    Sort the given array;
Use an boolean array used to record whether the element with corresponding index has been used;
Judge whether current element is equal to previous element (nums[i] == nums[i - 1])
and previous element is used or not (used[i - 1]).
     */
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if(nums == null || nums.length == 0) return res;
        Arrays.sort(nums);
        helper(res, new ArrayList<>(), nums,new boolean[nums.length]);

        return res;
    }

    public void helper(List<List<Integer>> res,  List<Integer> select,int[] nums, boolean[] used) {

        if(nums.length == select.size()) {
            res.add(new ArrayList<>(select));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if(used[i] || i > 0 && nums[i] == nums[i-1] && !used[i-1])   // remove duplicate
                continue;

            used[i] = true;
            select.add(nums[i]);
            helper(res, select, nums, used);
            used[i] = false;
            select.remove(select.size() -1);
        }

    }


/*
你对比一下之前的标准全排列解法代码，这段解法代码只有两处不同：

1、对nums进行了排序。

2、添加了一句额外的剪枝逻辑。

类比输入包含重复元素的子集/组合问题，你大概应该理解这么做是为了防止出现重复结果。

但是注意排列问题的剪枝逻辑，和子集/组合问题的剪枝逻辑略有不同：新增了!used[i - 1]的逻辑判断。

这个地方理解起来就需要一些技巧性了，且听我慢慢到来。为了方便研究，依然把相同的元素用上标'以示区别。


假设输入为nums = [1,2,2']，标准的全排列算法会得出如下答案：

[
    [1,2,2'],[1,2',2],
    [2,1,2'],[2,2',1],
    [2',1,2],[2',2,1]
]
显然，这个结果存在重复，比如[1,2,2']和[1,2',2]应该只被算作同一个排列，但被算作了两个不同的排列。

所以现在的关键在于，如何设计剪枝逻辑，把这种重复去除掉？

答案是，保证相同元素在排列中的相对位置保持不变
比如说nums = [1,2,2']这个例子，我保持排列中2一直在2'前面。

这样的话，你从上面 6 个排列中只能挑出 3 个排列符合这个条件：

[ [1,2,2'],[2,1,2'],[2,2',1] ]
这也就是正确答案。

进一步，如果nums = [1,2,2',2'']，我只要保证重复元素2的相对位置固定，比如说2 -> 2' -> 2''，也可以得到无重复的全排列结果。

仔细思考，应该很容易明白其中的原理：

标准全排列算法之所以出现重复，是因为把相同元素形成的排列序列视为不同的序列，但实际上它们应该是相同的；而如果固定相同元素形成的序列顺序，当然就避免了重复。

那么反映到代码上，你注意看这个剪枝逻辑：

// 新添加的剪枝逻辑，固定相同的元素在排列中的相对位置
if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
    // 如果前面的相邻相等元素没有用过，则跳过
    continue;
}
// 选择 nums[i]
当出现重复元素时，比如输入nums = [1,2,2',2'']，2'只有在2已经被使用的情况下才会被选择，2''只有在2'已经被使用的情况下才会被选择，这就保证了相同元素在排列中的相对位置保证固定。

好了，这样包含重复输入的排列问题也解决了。
 */

    List<List<Integer>> res = new LinkedList<>();
    LinkedList<Integer> track = new LinkedList<>();
    boolean[] used;
    public List<List<Integer>> permuteUnique1(int[] nums) {
        Arrays.sort(nums);
        used = new boolean[nums.length];
        backtrack(nums);
        return res;

    }

    void backtrack(int[] nums) {
        if(track.size() == nums.length) {
            res.add(new LinkedList<>(track));
            return;
        }

        for(int i = 0; i < nums.length; i++) {
            if(used[i]) {
                continue;
            }
            // 新添加的剪枝逻辑，固定相同的元素在排列中的相对位置
            if(i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
                continue;
            }

            track.add(nums[i]);
            used[i] = true;
            backtrack(nums);
            track.removeLast();
            used[i] = false;
        }
    }

}
