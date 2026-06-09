package LeetCode.Tree;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class BinaryTreePaths257Test {
    TreeNode treeNode;
    @Before
    public void beforeRun() {
        treeNode = new TreeNode(1);
        treeNode.right = new TreeNode(3);
        treeNode.left = new TreeNode(2);
        treeNode.left.right = new TreeNode(5);
    }

    @Test
    public void binaryTreePaths() {
        BinaryTreePaths257 binaryTreePaths257 = new BinaryTreePaths257();

        List<String> res =  binaryTreePaths257.binaryTreePaths(treeNode);
        assertArrayEquals(new String[] {"1->2->5", "1->3"}, res.toArray());
    }
}