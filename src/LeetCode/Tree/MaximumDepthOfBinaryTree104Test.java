package LeetCode.Tree;

import org.junit.Test;

import java.util.TreeMap;

import static org.junit.Assert.*;

public class MaximumDepthOfBinaryTree104Test {

    @Test
    public void maxDepth() {

        TreeNode treeNode = new TreeNode(3);

        treeNode.left = new TreeNode(9);
        treeNode.right = new TreeNode(20);
        treeNode.left.left = new TreeNode(15);
        treeNode.right.right = new TreeNode(7);

        MaximumDepthOfBinaryTree104 maximumDepthOfBinaryTree104 = new MaximumDepthOfBinaryTree104();

        assertEquals(3, maximumDepthOfBinaryTree104.maxDepth(treeNode));


    }

    @Test
    public void maxDepth2() {

        TreeNode treeNode = new TreeNode(1);

        treeNode.left = new TreeNode(2);

        MaximumDepthOfBinaryTree104 maximumDepthOfBinaryTree104 = new MaximumDepthOfBinaryTree104();

        assertEquals(2, maximumDepthOfBinaryTree104.maxDepth(treeNode));


    }

    @Test
    public void maxDepth3() {

        TreeNode treeNode = new TreeNode(1);

        treeNode.left = new TreeNode(2);

        MaximumDepthOfBinaryTree104 maximumDepthOfBinaryTree104 = new MaximumDepthOfBinaryTree104();

        assertEquals(2, maximumDepthOfBinaryTree104.maxDepth_BFS(treeNode));


    }
}