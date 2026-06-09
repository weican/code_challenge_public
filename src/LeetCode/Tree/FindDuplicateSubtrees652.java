package LeetCode.Tree;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class FindDuplicateSubtrees652 {
    // 记录所有子树以及出现的次数
    HashMap<String, Integer> memo = new HashMap<>();
    // 记录重复的子树根节点
    List<TreeNode> res = new LinkedList<>();
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        build(root);
        System.out.println(res);
        return res;
    }

    String build(TreeNode root) {
        if(root == null) return null;

        String left = build(root.left);
        String right = build(root.right);

        String subTree = left + "," + right + "," + root.val;

        int freq  = memo.getOrDefault(subTree, 0);
        // 多次重复也只会被加入结果集一次
        if (freq == 1) {
            res.add(root);
        }
        // 给子树对应的出现次数加一
        memo.put(subTree, freq + 1);
        return subTree;

    }
}
