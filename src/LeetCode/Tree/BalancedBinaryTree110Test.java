package LeetCode.Tree;

import org.junit.Test;

import static org.junit.Assert.*;

public class BalancedBinaryTree110Test {

    @Test
    public void isBalanced() {
        BalancedBinaryTree110 balancedBinaryTree110 = new BalancedBinaryTree110();

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        assertEquals(true, balancedBinaryTree110.isBalanced(root));
    }
}