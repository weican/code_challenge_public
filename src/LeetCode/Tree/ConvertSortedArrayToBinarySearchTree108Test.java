package LeetCode.Tree;

import org.junit.Test;

import static org.junit.Assert.*;

public class ConvertSortedArrayToBinarySearchTree108Test {

    @Test
    public void sortedArrayToBST() {
        ConvertSortedArrayToBinarySearchTree108 tree =
                new ConvertSortedArrayToBinarySearchTree108();

        TreeNode root = tree.sortedArrayToBST(new int[] {-10,-3,0,5,9});

        assertEquals(0, root.val);
        assertEquals(-3, root.left.val);
        assertEquals(9, root.right.val);


    }
}