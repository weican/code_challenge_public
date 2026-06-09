package LeetCode.DFS_BFS;

import org.junit.Test;

import static org.junit.Assert.*;

public class CountCompleteTreeNodes222Test {

    @Test
    public void countNodes() {
        CountCompleteTreeNodes222 countCompleteTreeNodes222 = new CountCompleteTreeNodes222();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(6);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
//        assertEquals(6, countCompleteTreeNodes222.countNodes(root));
        assertEquals(6, countCompleteTreeNodes222.countNodes2(root));
    }
}
