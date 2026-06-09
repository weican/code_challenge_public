from typing import Optional

class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution:
    def maxDepth(self, root: Optional[TreeNode]) -> int:
        return self.dfs(root, 0)
    def dfs(self, root: Optional[TreeNode], d: int) -> int:
        if not root:
            return d
        
        l = self.dfs(root.left, d+1)
        r = self.dfs(root.right, d+1)
        return max(l,r)