package LeetCode.Sort;

import LeetCode.Tree.TreeNode;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class AllElementsInTwoBinarySearchTrees1305Test {

    @Test
    public void getAllElements() {
        AllElementsInTwoBinarySearchTrees1305 tree = new AllElementsInTwoBinarySearchTrees1305();
        TreeNode head1 = new TreeNode(2);
        head1.left = new TreeNode(1);
        head1.right = new TreeNode(4);

        TreeNode head2 = new TreeNode(1);
        head2.left = new TreeNode(0);
        head2.right = new TreeNode(3);

        List<Integer> res = tree.getAllElements(head1, head2);
//        int[] ans = res.stream().mapToInt(i->i).toArray();
        assertArrayEquals(new Integer[] {0,1,1,2,3,4}, res.toArray(new Integer[res.size()]));
    }
}