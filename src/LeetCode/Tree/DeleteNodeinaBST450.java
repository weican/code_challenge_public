package LeetCode.Tree;

public class DeleteNodeinaBST450 {
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null) return null;

        if(root.val == key) {
            // 这两个 if 把情况 1 和 2 都正确处理了
            if(root.left == null) return root.right;
            if(root.right == null) return root.left;
            // 处理情况 3
            // 获得右子树最小的节点
            TreeNode min = getMin(root.right);
            // 删除右子树最小的节点
            root.right = deleteNode(root.right, min.val);
            // 用右子树最小的节点替换 root 节点
            min.left = root.left;
            min.right = root.right;
            root = min;
        } else if(root.val > key) {
            root.left = deleteNode(root.left, key);
        } else if(root.val < key) {
            root.right = deleteNode(root.right, key);
        }

        return root;
    }

    TreeNode getMin(TreeNode node) {
        while(node.left != null) node = node.left;
        return node;
    }
}
