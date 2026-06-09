package LeetCode.Tree;


import java.util.HashMap;
import java.util.Map;

public class PathSumIII437 {
    /*
    You are given a binary tree in which each node contains an integer value.

Find the number of paths that sum to a given value.

The path does not need to start or end at the root or a leaf,
 but it must go downwards (traveling only from parent nodes to child nodes).

The tree has no more than 1,000 nodes and the values are in the range -1,000,000 to 1,000,000.

Example:

root = [10,5,-3,3,2,null,11,3,-2,null,1], sum = 8

      10
     /  \
    5   -3
   / \    \
  3   2   11
 / \   \
3  -2   1

Return 3. The paths that sum to 8 are:

1.  5 -> 3
2.  5 -> 2 -> 1
3. -3 -> 11
     */
    /*
    So the idea is similar as Two sum, using HashMap to store ( key : the prefix sum, value : how many ways get to this prefix sum) ,
    and whenever reach a node, we check if prefix sum - target exists in hashmap or not, if it does,
    we added up the ways of prefix sum - target into res.
For instance : in one path we have 1,2,-1,-1,2, then the prefix sum will be: 1, 3, 2, 1, 3, let's say we want to find target sum is 2,
 then we will have{2}, {1,2,-1}, {2,-1,-1,2} and {2}ways.

I used global variable count, but obviously we can avoid global variable by passing the count from bottom up.
The time complexity is O(n). This is my first post in discuss, open to any improvement or criticism. :)
     */
    /*
    1. The prefix stores the sum from the root to the current node in the recursion
    2.The map stores <prefix sum, frequency> pairs before getting to the current node. We can imagine a path from the root to the current node.
     The sum from any node in the middle of the path to the current node = the difference between the sum from the root to the current node
     and the prefix sum of the node in the middle.
    3.We are looking for some consecutive nodes that sum up to the given target value, which means the difference discussed in 2.
     should equal to the target value. In addition, we need to know how many differences are equal to the target value.
    4.Here comes the map. The map stores the frequency of all possible sum in the path to the current node. If the difference
    between the current sum and the target value exists in the map,
     there must exist a node in the middle of the path, such that from this node to the current node, the sum is equal to the target value.
    5.Note that there might be multiple nodes in the middle that satisfy what is discussed in 4. The frequency in the map is used to help with this.

    6.Therefore, in each recursion, the map stores all information we need to calculate the number of ranges that sum up to target.
     Note that each range starts from a middle node, ended by the current node.
    7.To get the total number of path count, we add up the number of valid paths ended by EACH node in the tree.

    8.Each recursion returns the total count of valid paths in the subtree rooted at the current node. And this sum can be divided into three parts:
- the total number of valid paths in the subtree rooted at the current node's left child
- the total number of valid paths in the subtree rooted at the current node's right child
- the number of valid paths ended by the current node

     */
    /*
    https://leetcode.com/problems/path-sum-iii/discuss/91884/Simple-AC-Java-Solution-DFS?fbclid=IwAR3F4XXQ1I69bDFwjV2JkAuEtvns8dekiRvjOtKPfjNSRAJ1wB4kOWXrULI
     */
    public int pathSum(TreeNode root, int sum) {
        Map<Integer, Integer> preSum = new HashMap<>();
        preSum.put(0,1);
        int tmp =  helper(root, 0, sum, preSum);
        return tmp;
    }

    private int helper(TreeNode root, int currSum, int target, Map<Integer, Integer> preSum) {
        if(root == null)
            return 0;

        // update the prefix sum by adding the current val
        currSum += root.val;
        // get the number of valid path, ended by the current node
        int res = preSum.getOrDefault(currSum - target, 0);
        // update the map with the current sum, so the map is good to be passed to the next recursion
        preSum.put(currSum, preSum.getOrDefault(currSum,0)+1);
        // add the 3 parts discussed in 8. together
        res += helper(root.left, currSum, target, preSum) + helper(root.right,currSum, target, preSum);
        // restore the map, as the recursion goes from the bottom to the top
        preSum.put(currSum, preSum.get(currSum) - 1);

        return res;

    }
}
