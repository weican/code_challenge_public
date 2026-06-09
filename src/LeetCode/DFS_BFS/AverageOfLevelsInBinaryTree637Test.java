package LeetCode.DFS_BFS;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class AverageOfLevelsInBinaryTree637Test {

    @Test
    public void averageOfLevels() {
        AverageOfLevelsInBinaryTree637 average = new AverageOfLevelsInBinaryTree637();
        TreeNode node = new TreeNode(3);
        node.left = new TreeNode(9);
        node.right = new TreeNode(20);
        node.right.left = new TreeNode(15);
        node.right.right = new TreeNode(7);
        var res = average.averageOfLevels(node);
        Double[] tmp = new Double[res.size()];
        tmp = res.toArray(tmp);
        assertArrayEquals(new Double[] {3.0, 14.5, 11.0}, tmp);
    }
}