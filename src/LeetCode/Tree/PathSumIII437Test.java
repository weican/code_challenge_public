package LeetCode.Tree;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class PathSumIII437Test {
    TreeNode treeNode;
    @Before
    public void beforeRun() {
        treeNode = new TreeNode(2);
        treeNode.right = new TreeNode(6);
//        treeNode.left = new TreeNode(5);
//        treeNode.right.right = new TreeNode(11);
//        treeNode.left.right = new TreeNode(2);
    }

    @Test
    public void pathSum() {
        PathSumIII437 pathSumIII437 = new PathSumIII437();
        assertEquals(1, pathSumIII437.pathSum(treeNode,8));

    }
}