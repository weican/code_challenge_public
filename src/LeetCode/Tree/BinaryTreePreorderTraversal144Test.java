package LeetCode.Tree;

import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class BinaryTreePreorderTraversal144Test {

    BinaryTreePreorderTraversal144 binaryTreePreorderTraversal144 = new BinaryTreePreorderTraversal144();
    TreeNode treeNode;

    @Before
    public void beforeRun() {
        treeNode = new TreeNode(1);
        treeNode.right = new TreeNode(2);
        treeNode.right.right = new TreeNode(3);
    }

    @Test
    public void preorderTraversal() {
        assertArrayEquals(new Integer[] {1,2, 3},  binaryTreePreorderTraversal144.preorderTraversal(treeNode).toArray(new Integer[0]));
    }

    @Test
    public void preorderTraversal2() {
        assertArrayEquals(new Integer[] {1,2, 3},  binaryTreePreorderTraversal144.preorderTraversal2(treeNode).toArray(new Integer[0]));
    }
}