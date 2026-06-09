package LeetCode.Tree;

import java.util.LinkedList;
import java.util.Queue;

public class MaximumDepthOfBinaryTree104 {
    /*
    Given a binary tree, find its maximum depth.

The maximum depth is the number of nodes along the longest path from the root node down to the farthest leaf node.

Note: A leaf is a node with no children.

Example:

Given binary tree [3,9,20,null,null,15,7],

    3
   / \
  9  20
    /  \
   15   7
return its depth = 3.

我們可以用DFS 或BFS 進行計算最深的層數
     */

    int depth = 0;

    public int maxDepth(TreeNode root) {

        if (root == null) return 0;
        else depth = 1;

        calDepth(root, depth);

        return  depth;
    }

    void calDepth(TreeNode node, int count) {

        if(node == null) return;

        if(count > depth)
            depth = count;

        if (node.left != null) {
            calDepth(node.left, count+1);
        }

        if(node.right != null) {
            calDepth(node.right, count+1);
        }

    }

    public int maxDepth_BFS(TreeNode root) {

        if(root == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int count = 0;

        while(!queue.isEmpty()) {
            int size = queue.size();
            while(size-- > 0) {
                TreeNode node = queue.poll();
                if(node.right != null)
                    queue.offer(node.right);

                if(node.left != null)
                    queue.offer(node.left);
            }
            count++;
        }
        return count;

    }
}
