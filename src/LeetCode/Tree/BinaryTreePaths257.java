package LeetCode.Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class BinaryTreePaths257 {
    /*
    Given a binary tree, return all root-to-leaf paths.

Note: A leaf is a node with no children.

Example:

Input:

   1
 /   \
2     3
 \
  5

Output: ["1->2->5", "1->3"]

Explanation: All root-to-leaf paths are: 1->2->5, 1->3
     */
    /*
    https://leetcode.com/problems/binary-tree-paths/discuss/68258/Accepted-Java-simple-solution-in-8-lines
    First let's work on the balanced tree situation:

It should be obvious to see now that each node will contribute to the total time cost an amount of length of the path from the root to this node.
The problem is to see how to sum up these paths' lengths for N nodes altogether.

Denote the time complexity for N nodes as T(N).

Suppose we do have that balanced tree now (and also N is 2^N-1 for simplicity of discussion).
Amd we know that N/2 nodes lie at the leaf/deepest level of the BST since it's balanced binary tree.

We easily have this recurrence formula:
T(N) = T(N/2) + (N/2) * lgN

Which means, we have N nodes, with half lying on the deepest (the lgNth) level. The sum of path lengths for N nodes equals
 to sum of path lengths for all nodes except those on the lgN-th level plus the sum of path lengths for those nodes on the lgN-th level.

This recurrence is not hard to solve. I did not try to work out the exact solution since the discussion above in itself are
 in essence a little blurry on corner cases, but it is easy to discover that T(N) = O(NlgN).

To Generalize: Let's Start with Worst-Case
The problem left here now, is a balanced tree the best-case or the worst-case? I was convinced it was the worst case before I doodled some tree up and found otherwise.

The worst case is actually when all nodes lie up to a single line like a linked list, and the complexity in this case is easily calculable as O(N^2). But how do we prove that?

the proof is easier than you think. Just use induction. Suppose we have N - 1 nodes in a line, and by inductive hypothesis
we claim that this tree is the max-path-sum tree for N-1 nodes. We just have to prove that the max-path-sum tree for
N nodes is also a single line. How do you prove it? Well suppose that you see the N-1-node line here, and you want to add
the N-th node, where would you put it? Of course the deepest level so that the new node gets maximum depth.

Best-Case
Proving that the best case is the balanced tree can be a little trickier. By some definition, A tree where no leaf is much
farther away from the root than any other leaf. Suppose we define much farther as like 2 steps farther.
Then for the purpose of contradiction, suppose the min-path-sum tree for N nodes is not balanced,
then there is a leaf A that is at least 2 steps further to the root than another leaf B. Then we can always move A to be the direct descendant of B
(since B is leaf, there is an opening) resulting in a tree with smaller sum of paths. Thus the contradiction.
This proof is a little informal, but I hope the idea is clear.

Conclusion: Upper and Lower Bounds
In conclusion, the complexity of this program is Ω(NlgN) ~ O(N^2).

Optimization: How About Mutability
I do think that the main cost incurred in this algorithm is a result of the immutability of String and the consequent allocation and copying.
Intuitively, it seems like that StringBuilder could help. Using StringBuilder, we could make sure that String allocation and
copying only happens when we are at a leaf. That means, the cost would be now sum of length of all root-to-leaf paths rather than
sum of length of all root-to-node paths. This is assuming that StringBuilder.append and StringBuilder.setLength can work in O(1) or at least less than O(N) time.
     */
    public List<String> binaryTreePaths(TreeNode root) {

        List<String> res = new ArrayList<String>();
        if(root == null){
            return res;
        }
        StringBuilder sb = new StringBuilder();
        dfs(root, res, sb);
        return res;
    }

    private void dfs(TreeNode root, List<String> res, StringBuilder sb) {
        if(root.left == null && root.right == null){
            sb.append(""+ root.val);
            res.add(sb.toString());
            return;
        }
        if(root.left != null){
            String prev = sb.toString();
            sb.append(root.val + "->");
            dfs(root.left, res, sb);
            sb = new StringBuilder(prev);
        }
        if(root.right != null){
            sb.append(root.val + "->");
            dfs(root.right, res, sb);
        }
    }

    private void helper(TreeNode root, List<String> res, String sb) {
        if(root == null) {
            return;
        }

        sb = sb + "->" + root.val;

        if(root.left == null && root.right == null) {
            res.add(sb.substring(2));
            return;
        }

        if(root.left != null) {
            helper(root.left, res, sb);
        }

        if(root.right != null) {
            helper(root.right, res, sb);
        }


    }

    private List<String> ans = new LinkedList<>();

    public List<String> binaryTreePaths2(TreeNode root) {
        dfs2(root, "");
        return ans;
    }

    private void dfs2(TreeNode node, String prefix) {
        if (node == null) {
            return;
        }

        prefix += Integer.toString(node.val);
        if (node.left == null && node.right == null) {
            ans.add(prefix);
        }
        prefix += "->";

        dfs2(node.left, prefix);
        dfs2(node.right, prefix);
    }


}
