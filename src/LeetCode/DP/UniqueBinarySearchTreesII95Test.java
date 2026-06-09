package LeetCode.DP;

import LeetCode.Tree.TreeNode;
import org.junit.Test;

import java.util.List;

public class UniqueBinarySearchTreesII95Test {

    @Test
    public void generateTrees() {
        UniqueBinarySearchTreesII95 uniqueBinarySearchTreesII95 = new UniqueBinarySearchTreesII95();

        List<TreeNode> treeNodes = uniqueBinarySearchTreesII95.generateTrees(3);

        System.out.println(treeNodes.toArray().length);
    }
}