package LeetCode.DFS_BFS;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class BinaryTreeLevelOrderTraversal102Test {

    @Test
    public void levelOrder() {
        BinaryTreeLevelOrderTraversal102 binaryTreeLevelOrderTraversal102
                = new BinaryTreeLevelOrderTraversal102();

        TreeNode node = new TreeNode(3);
        node.left = new TreeNode(9);
        node.right = new TreeNode(20);
        node.right.left = new TreeNode(15);
        node.right.right = new TreeNode(7);
        List<List<Integer>>  res = binaryTreeLevelOrderTraversal102.levelOrder(node);

        List<Integer> temp1 = res.get(0);
        assertEquals(3, temp1.get(0).intValue());

        List<Integer> temp2 = res.get(1);
        Integer[] intTemp2 = new Integer[temp2.size()];
        intTemp2 = temp2.toArray(intTemp2);
        assertArrayEquals(new Integer[] {9,20}, intTemp2);

        temp2 = res.get(2);
        intTemp2 = new Integer[temp2.size()];
        intTemp2 = temp2.toArray(intTemp2);
        assertArrayEquals(new Integer[] {15,7}, intTemp2);


    }
}