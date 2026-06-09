package LeetCode.Tree;

public class ConstructBinarySearchTreefromPreorderTraversal1008 {
    /*
 so we follow steps:
1>we create the node
2>we traverse the array for values which are less than the current node!--
these values will become our left subtree.
we stop whenever we get a value larger than the current root of the subtree!
3>we take the rest of the array(values whuch are greater than the value of the current root)-
these are the values which will make out right subtree!

so we make a root!
make the left subtree(recursively)
then make right subtree(recursively)
  */
    public TreeNode bstFromPreorder(int[] preorder) {

        return traverse(preorder, 0, preorder.length - 1);

    }

    TreeNode traverse(int[] preorder, int start, int end) {
        if(start > end) return null;

        TreeNode node = new TreeNode(preorder[start]);
        int i = 0;
        for(i = start; i <= end; i++) {
            if(preorder[i] > node.val)
                break;
        }

        node.left = traverse(preorder, start + 1, i-1);
        node.right = traverse(preorder, i, end);

        return node;

    }
}
