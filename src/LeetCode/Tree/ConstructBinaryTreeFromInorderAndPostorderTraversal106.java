package LeetCode.Tree;

import java.util.Map;
import java.util.HashMap;

public class ConstructBinaryTreeFromInorderAndPostorderTraversal106 {
    /*
    本题在属于二叉树遍历的经典题目，已知二叉树的两个遍历序列构造二叉树，有如下性质：

若已知先序和中序，则可以构造出唯一的二叉树

若已知先序和后序，则可以构造出多颗不同的二叉树

若已知中序和后序，则可以构造出唯一的二叉树

本题中我们已知的条件为中序遍历和后序遍历，所以我们一定可以构造出唯一的二叉树。


我们先将整棵树看作根节点和两颗子树，则其两种遍历得到的序列为

             in order
+------------+------+-------------+
| left child | root | right child |
+------------+------+-------------+

            post order
+------------+-------------+------+
| left child | right child | root |
+------------+-------------+------+
可以肯定后序遍历序列中最后一个数一定是当前二叉树的根节点root。又因为二叉树不存在相同的数，我们可以找到root在中序遍历中位置p。

则我们可以分别找到两颗子树对应的中序和后序遍历：

左子树的中序 = inOrder[1 .. p - 1]
左子树的后序 = postOrder[1 .. p - 1]
右子树的中序 = inOrder[p + 1 .. n]
右子树的后序 = postOrder[p .. n - 1]
在此基础上我们就可以递归处理两颗子树。

当我们发现当前中序遍历和后序遍历长度都为 1 的时候，也就找到了叶子节点，此时我们开始回溯。

http://www.noteanddata.com/leetcode-106-Construct-Binary-Tree-from-Inorder-and-Postorder-Traversal-java-solution-note-3.html

前面写了递归的解法， http://www.noteanddata.com/leetcode-106-Construct-Binary-Tree-from-Inorder-and-Postorder-Traversal-java-solution-note-2.html
但是， 这个题目其实有一个条件， 前面没有仔细说， 就是二叉树的每个节点的值都是不一样的。 这个条件其实非常重要，原因是，
我们从postorder的最后一个可以得到root的值， 但是在inorder中遍历的时候，就是根据这个值来找inorder的.
否则如果有重复的值的话，那是不知道那个值是根节点的

所以， 这里每次找这个根节点的值，不需要循环去遍历， 可以提前建立value->index的map，
然后每次直接在map里面找就好了
     */
    public TreeNode buildTree(int[] inorder, int[] postorder) {

        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        
        return buildTree(inorder, 0, inorder.length-1, postorder, 0, postorder.length-1, map);
    }

    private TreeNode buildTree(int[] inorder, int inStart, int inEnd, int[] postorder, int postStart, int postEnd, Map<Integer, Integer> map) {

        if(inStart > inEnd) return null;

        TreeNode root = new TreeNode(postorder[postEnd]);
        int i = map.get(root.val);
        int len = i - inStart;

        root.left = buildTree(inorder, inStart, i - 1, postorder, postStart, postStart + len -1, map);
        root.right = buildTree(inorder, i + 1, inEnd, postorder, postStart + len, postEnd - 1, map);

        return root;
    }

    public TreeNode buildTree2(int[] inorder, int[] postorder) {
        return build(inorder, 0, inorder.length - 1,
                postorder, 0, postorder.length - 1);
    }
    TreeNode build(
            int[] inorder, int inStart, int inEnd,
            int[] postorder, int postStart, int postEnd) {

        if(inStart > inEnd) return null;

        int rootVal= postorder[postEnd];
        int index = 0;
        for(int i = inStart; i <= inEnd; i++) {
            if(inorder[i] == rootVal) {
                index = i;
                break;
            }
        }

        int leftSize = index - inStart;
        TreeNode root = new TreeNode(rootVal);
        root.left = build(inorder, inStart, index - 1,
                postorder, postStart, postStart + leftSize - 1 );
        root.right = build(inorder, index + 1, inEnd,
                postorder, postStart + leftSize,
                postEnd - 1);

        return root;

    }
}
