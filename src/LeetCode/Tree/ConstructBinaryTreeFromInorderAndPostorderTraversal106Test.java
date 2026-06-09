package LeetCode.Tree;

import org.junit.Test;

import static org.junit.Assert.*;

public class ConstructBinaryTreeFromInorderAndPostorderTraversal106Test {

    @Test
    public void buildTree() {
        ConstructBinaryTreeFromInorderAndPostorderTraversal106 tree = new ConstructBinaryTreeFromInorderAndPostorderTraversal106();

        TreeNode node = tree.buildTree(new int[] {9,3,15,20,7}, new int[] {9,15,7,20,3});

        assertEquals(3, node.val);
        assertEquals(9, node.left.val);
        assertEquals(20, node.right.val);

        TreeNode node1 = tree.buildTree2(new int[] {9,3,15,20,7}, new int[] {9,15,7,20,3});

        assertEquals(3, node1.val);
        assertEquals(9, node1.left.val);
        assertEquals(20, node1.right.val);


    }
}