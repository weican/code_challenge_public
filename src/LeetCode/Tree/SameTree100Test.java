package LeetCode.Tree;

import org.junit.Test;

import static org.junit.Assert.*;

public class SameTree100Test {

    @Test
    public void isSameTree() {
        TreeNode treeNodeA = new TreeNode(1);

        treeNodeA.left = new TreeNode(2);

        TreeNode treeNodeB = new TreeNode(1);

        treeNodeA.right = new TreeNode(2);

        SameTree100 sameTree100 = new SameTree100();

        assertEquals(false, sameTree100.isSameTree(treeNodeA, treeNodeB));

    }
}