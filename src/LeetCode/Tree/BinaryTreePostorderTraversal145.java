package LeetCode.Tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class BinaryTreePostorderTraversal145 {

    public List<Integer> postorderTraversal(TreeNode root) {

        List<Integer> res = new ArrayList<>();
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
        Collections.reverse(res);  // add here, same as 144

        return  res;

    }
}
