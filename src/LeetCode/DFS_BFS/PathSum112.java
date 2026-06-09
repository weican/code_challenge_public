package LeetCode.DFS_BFS;


import LeetCode.Tree.TreeNode;

public class PathSum112 {
    /*
    Given a binary tree and a sum, determine if the tree has a root-to-leaf path such that adding up all the values along the path equals the given sum.

Note: A leaf is a node with no children.

Example:

Given the below binary tree and sum = 22,

      5
     / \
    4   8
   /   / \
  11  13  4
 /  \      \
7    2      1
return true, as there exist a root-to-leaf path 5->4->11->2 which sum is 22.
     */
    public boolean hasPathSum(TreeNode root, int sum) {
        if(root == null)
            return false;

        if(root.left == null && root.right == null)
            return root.val == sum;

        return hasPathSum(root.left, sum - root.val) ||
        hasPathSum(root.right, sum - root.val);

    }


    boolean ans = false;
    public boolean hasPathSum2(TreeNode root, int sum) {

        helper(root, sum);
        return ans;
    }

    void helper(TreeNode root, int sum) {
        if(root == null || ans == true) {
            return;
        }

        if(root.right == null && root.left == null) {
            ans = sum == root.val;
            return;
        }


        helper(root.right, sum - root.val);
        helper(root.left, sum - root.val);
    }


    boolean res = false;
    public boolean hasPathSum3(TreeNode root, int targetSum) {
        backtrack(root, targetSum);
        return res;
    }

    void backtrack(TreeNode root, int sum) {
        if(root == null) {
            return;
        }

        if(root.left == null && root.right == null) {
            if(sum == root.val)
                res = true;
            return;
        }

        backtrack(root.left, sum - root.val);
        backtrack(root.right, sum - root.val);

    }
}
