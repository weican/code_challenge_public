package LeetCode.DFS_BFS;

import LeetCode.Tree.TreeNode;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class KthSmallestElementInABST230Test {

    @Test
    public void kthSmallest() {

        TreeNode treeNode;
//        treeNode = new TreeNode(3);
//        treeNode.right = new TreeNode(4);
//        treeNode.left = new TreeNode(1);
//        treeNode.left.right = new TreeNode(2);
//        KthSmallestElementInABST230 kthSmallestElementInABST230 = new KthSmallestElementInABST230();
//        assertEquals(1, kthSmallestElementInABST230.kthSmallest1(treeNode,1));

        treeNode = new TreeNode(5);
        treeNode.right = new TreeNode(6);
        treeNode.left = new TreeNode(3);
        treeNode.left.left = new TreeNode(2);
        treeNode.left.left.left = new TreeNode(1);
        treeNode.left.right = new TreeNode(4);
        KthSmallestElementInABST230 kthSmallestElementInABST230 = new KthSmallestElementInABST230();
        assertEquals(3, kthSmallestElementInABST230.kthSmallest1(treeNode,3));

//        assertEquals(1, kthSmallestElementInABST230.kthSmallest(treeNode,1));
    }
}