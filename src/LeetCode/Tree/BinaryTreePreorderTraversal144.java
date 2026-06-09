package LeetCode.Tree;

import java.util.*;

public class BinaryTreePreorderTraversal144 {
    /*
    Given a binary tree, return the preorder traversal of its nodes' values.

Example:

Input: [1,null,2,3]
   1
    \
     2
    /
   3

Output: [1,2,3]
Follow up: Recursive solution is trivial, could you do it iteratively?
     */

    /*
       stack 記錄上一個node right and left, 並且pop並執行
     */
    public List<Integer> preorderTraversal(TreeNode root) {

        List<Integer> res = new LinkedList<>();
        Stack<TreeNode> stack = new Stack<>();

        stack.push(root);

        while(!stack.isEmpty()) {
            TreeNode node = stack.pop();
            if(node != null) {
                res.add(node.val);
                stack.push(node.left);
                stack.push(node.right);
            }
        }
        return res;

    }

    public List<Integer> preorderTraversal2(TreeNode root) {

        List<Integer> res = new LinkedList<>();
        helper(root, res);

        return res;
    }

    void helper(TreeNode node, List<Integer> res) {

        if(node == null) return;
        res.add(node.val);

        helper(node.left, res);
        helper(node.right, res);


    }
}
