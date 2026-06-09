package LeetCode.Tree;


import LeetCode.Tree.TreeNode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class PseudoPalindromic1457 {
   /*
   5418. Pseudo-Palindromic Paths in a Binary Tree
   Given a binary tree where node values are digits from 1 to 9. A path in the binary tree is said to be
   pseudo-palindromic if at least one permutation of the node values in the path is a palindrome.

Return the number of pseudo-palindromic paths going from the root node to leaf nodes.

    2
  3     1
3  1      1
Input: root = [2,3,1,3,1,null,1]
Output: 2
Explanation: The figure above represents the given binary tree. There are three paths going from the root node to leaf nodes:
the red path [2,3,3], the green path [2,1,1], and the path [2,3,1]. Among these paths only red path and green path are pseudo-palindromic
paths since the red path [2,3,3]  can be rearranged in [3,2,3] (palindrome) and the green path [2,1,1] can be rearranged in [1,2,1] (palindrome).


      2
   1     1
 1   3
      1

 Input: root = [2,1,1,1,3,null,null,null,null,null,1]
Output: 1
Explanation: The figure above represents the given binary tree. There are three paths going from the root node to leaf nodes:
the green path [2,1,1], the path [2,1,3,1], and the path [2,1].
Among these paths only the green path is pseudo-palindromic since [2,1,1] can be rearranged in [1,2,1] (palindrome).
    */

    public int pseudoPalindromicPaths (TreeNode root) {

        int[] arr = new int[10];
        return helper(root, arr, 0);
    }

    private int helper(TreeNode root, int[] tmp, int count) {

        if(root == null) {

            return count;
        }

        tmp[root.val]++;
        if(root.left == null && root.right == null) {

            if(isPalindromic(tmp)) {
                count++;
            }

        } else {
            count = helper(root.left, tmp, count) + helper(root.right, tmp, count);
        }
        tmp[root.val]--;
        return count;
    }

    boolean isPalindromic(int[] tmp) {

        int ans = 0;
        for(int i = 0; i < tmp.length; i++) {
            if( tmp[i] % 2 == 1) {
                if(ans == 0)
                    ans = 1;
                else return false;
            }

        }

        return true;
    }
}

