package LeetCode.Tree;

public class ConvertBSTtoGreaterTree538 {
    public TreeNode convertBST(TreeNode root) {
        return  helper(root);
    }
    int sum = 0;

    TreeNode helper(TreeNode root) {
        if(root == null) return null;

        helper(root.right);
        sum += root.val;
        root.val = sum;

        helper(root.left);

        return root;


    }
}
