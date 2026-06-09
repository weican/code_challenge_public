package LeetCode.Tree;

import java.util.Map;
import java.util.HashMap;

public class ConstructBinaryTreeFromPreorderAndInorderTraversal105 {
    /*
    Given preorder and inorder traversal of a tree, construct the binary tree.

Note:
You may assume that duplicates do not exist in the tree.

For example, given

preorder = [3,9,20,15,7]
inorder = [9,3,15,20,7]
Return the following binary tree:

    3
   / \
  9  20
    /  \
   15   7

     */
    /*
    题目很简单，就是知道前序遍历和中序遍历让我们推二叉树的结构。

首先我们要知道前序遍历是先访问根节点，再访问左子树，再访问右子树。中序遍历先访问左子树，再访问根节点，最后访问右子树。

例如一棵树如下：

       A
   B       C
 D   E   F   G

前序遍历结果是A BDE CFG
中序遍历结果是DBE A FCG

我用空格分开了根节点、左子树和右子树。然后我们可以发现规律：

前序遍历的第一个节点是根节点，然后可以根据前序遍历和中序遍历找到左子树和右子树，然后递归分别求左子树和右子树的子树根节点即可。

1. 在inorder中寻找root的位置，从而从序列中分割出左右子树。

Inorder:     left subtree | root         | right subtree
Preorder:    root         | left subtree | right subtree
Postorder:   left subtree | right subtree| root

可见root是preorder序列的第一个节点，也是postorder的最后一个节点。所以给定这两个序列的任意一个我们即知道了root->val。通过搜索inorder序列，
可以定位root所在的位置，从而也得到了left subtree和right subtree的节点数。

2. 递归构建

当root，left/right subtree都确定后
root->left = construct(inorder(left subtree), preorder(left subtree))
root->right = construct(inorder(right subtree), preorder(right subtree))
     */
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < inorder.length; i++) {
            map.put(inorder[i],i);
        }
        TreeNode root = buildTree(preorder, 0, preorder.length -1, 0, inorder.length -1, map);
        return root;
    }

    private TreeNode buildTree(int[] preorder, int preStart, int preEnd, int inStart, int inEnd, Map<Integer, Integer> inMap) {
        if(preStart > preEnd || inStart > inEnd) {
            return null;
        }
        //前序遍历的第一个节点即该子树的根节点。
        TreeNode root = new TreeNode(preorder[preStart]);
        int inRoot = inMap.get(root.val);
        int numsLeft = inRoot - inStart;

        //然后我们就可以知道两个子树的起点和终点
        root.left = buildTree(preorder, preStart + 1, preStart + numsLeft, inStart, inRoot - 1, inMap);
        root.right = buildTree(preorder, preStart + numsLeft + 1, preEnd, inRoot + 1, inEnd, inMap);
        return root;

    }

    public TreeNode buildTree1(int[] preorder, int[] inorder) {
        return build(preorder, 0, preorder.length -1,
                inorder, 0, inorder.length -1
        );
    }
    TreeNode build(int[] preorder, int preStart, int preEnd,
                   int[] inorder, int inStart, int inEnd) {

        if(preStart > preEnd) return null;

        int rootVal = preorder[preStart];
        int index = 0;
        for (int i = inStart; i <= inEnd; i++) {
            if(inorder[i] == rootVal) {
                index = i;
                break;
            }
        }

        int leftSize = index - inStart;
        TreeNode root = new TreeNode(rootVal);

        root.left = build(preorder, preStart + 1, leftSize + preStart,
                inorder, inStart, index -1);

        root.right = build(preorder, preStart + leftSize + 1, preEnd,
                inorder, index + 1, inEnd );
        return root;
    }
}
