package LeetCode.Tree;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class BinaryTreeInorderTraversal94Test {

    BinaryTreeInorderTraversal94 binaryTreeInorderTraversal94 = new BinaryTreeInorderTraversal94();
    TreeNode treeNode;

    @Before
    public void beforeRun() {
        treeNode = new TreeNode(1);
        treeNode.right = new TreeNode(2);
        treeNode.right.left = new TreeNode(3);
    }

    @Test
    public void inorderTraversal() {

        assertArrayEquals(new Integer[] {1,3,2},  binaryTreeInorderTraversal94.inorderTraversal(treeNode).toArray());

    }

    @Test
    public void inorderTraversal2() {

        assertArrayEquals(new Integer[] {1,3,2},  binaryTreeInorderTraversal94.inorderTraversal2(treeNode).toArray());

    }
}