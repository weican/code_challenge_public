package LeetCode.Tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class BinaryTreeInorderTraversal94 {
    /*
    Given a binary tree, return the inorder traversal of its nodes' values.

Example:

Input: [1,null,2,3]
   1
    \
     2
    /
   3

Output: [1,3,2]
Follow up: Recursive solution is trivial, could you do it iteratively?
     */

    public List<Integer> inorderTraversal(TreeNode root) {

        List<Integer> res = new ArrayList<>();
        Stack<TreeNode> stack = new Stack<>();

        TreeNode curr = root;

        while(curr != null || !stack.isEmpty()) {
            while(curr != null) {
                stack.push(curr);
                curr = curr.left;  // always push left's node before we push right
            }

            curr = stack.pop();
            res.add(curr.val);
            curr = curr.right;

        }

        return res;

    }

    public List<Integer> inorderTraversal2(TreeNode root) {

        List<Integer> res = new ArrayList<>();
        helper(root, res);

        return res;
    }

    void helper(TreeNode node, List<Integer> res) {
        if(node == null) return;
        helper(node.left, res);
        res.add(node.val);
        helper(node.right, res);
    }


}
