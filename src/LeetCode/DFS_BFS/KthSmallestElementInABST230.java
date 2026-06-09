package LeetCode.DFS_BFS;

import LeetCode.Tree.TreeNode;

public class KthSmallestElementInABST230 {
    static int number = 0;
    static int count = 0;
    public int kthSmallest(TreeNode root, int k) {

        count = k;
        helper(root);
        return number;

    }

    private void helper(TreeNode n) {
        if(n.left != null)
            helper(n.left);
        count--;
        if(count == 0) {
            number = n.val;
            return;
        }

        if(n.right != null)
            helper(n.right);
    }

    public int kthSmallest1(TreeNode root, int k) {
        traverse(root, k);
        return res;
    }
    int res = 0;
    int rank = 0;
    void traverse(TreeNode root, int k){
        if(root == null) return;

        traverse(root.left, k);
        rank++;
        if(k == rank) {
            res = rank;
            return;
        }
        traverse(root.right, k);
    }
}
