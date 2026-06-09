package LeetCode.Tree;

import org.junit.Test;

import static org.junit.Assert.*;

public class ConstructBinaryTreeFromPreorderAndInorderTraversal105Test {

    @Test
    public void buildTree() {
        ConstructBinaryTreeFromPreorderAndInorderTraversal105 tree = new ConstructBinaryTreeFromPreorderAndInorderTraversal105();

        TreeNode node = tree.buildTree(new int[] {3,9,20,15,7}, new int[] {9,3,15,20,7});

        assertEquals(3, node.val);
        assertEquals(9, node.left.val);
        assertEquals(20, node.right.val);

        TreeNode node1 = tree.buildTree1(new int[] {3,9,20,15,7}, new int[] {9,3,15,20,7});

        assertEquals(3, node1.val);
        assertEquals(9, node1.left.val);
        assertEquals(20, node1.right.val);
    }
}