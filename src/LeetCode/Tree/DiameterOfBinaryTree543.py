from typing import Optional

# Definition for a binary tree node.
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right



class Solution:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        self.max = 0
        def helper(root):
            if root is None:
                return 0
            l = helper(root.left)
            r = helper(root.right)

            self.max = max(self.max, l + r)
            return max(l, r) + 1

        helper(root)
        return self.max