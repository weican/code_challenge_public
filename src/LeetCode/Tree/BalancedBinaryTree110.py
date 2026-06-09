from typing import Optional
class TreeNode:
    def __init__(self, val=0, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right

class Solution:
    def isBalanced(self, root: Optional[TreeNode]) -> bool:
        def checkHeight(node:Optional[TreeNode]) -> int:
            if node == None:
                return 0
            
            left = checkHeight(node.left)
            if left == -1:
                return -1
            
            right = checkHeight(node.right)
            if right == -1:
                return -1
            
            if abs(left - right) > 1:
                return -1
            
            return max(left, right) + 1
        return checkHeight(root) != -1
