package LeetCode.Tree;

public class LowestCommonAncestorOfaBinarySearchTree235 {

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        //https://www.youtube.com/watch?v=_H3WRgJCRMQ

        if(root == null || p.val == root.val || q.val == root.val) {
            return root;

        }

        if(p.val > root.val && q.val > root.val) {
            root =   lowestCommonAncestor(root.right, p, q);
        } else if(p.val < root.val && q.val < root.val) {
            root =   lowestCommonAncestor(root.left, p, q);
        }

        return root;

    }
}
