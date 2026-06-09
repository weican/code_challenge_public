package LeetCode.Sort;

import LeetCode.Tree.TreeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AllElementsInTwoBinarySearchTrees1305 {
    //: use sort() lib - Inorder traversal and sort.
    //Time & space: O(n), where n = total number of nodes in the 2 trees.
    //Note: Both Java and Python use Timsort (Credit to @StefanPochmann) to merge the 2 already sorted runs in O(n) time.
    //https://leetcode.com/problems/all-elements-in-two-binary-search-trees/discuss/463852/JavaPython-3-2-codes%3A-O(n)-time-w-analysis.
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {

        List<Integer> ans = new ArrayList<>();
        inorder(root1, ans);
        inorder(root2, ans);
        Collections.sort(ans);

        return ans;
    }

    private void inorder(TreeNode n, List<Integer> ans) {
        if(n == null) return;

        inorder(n.left,ans);
        ans.add(n.val);
        inorder(n.right, ans);
    }
}
