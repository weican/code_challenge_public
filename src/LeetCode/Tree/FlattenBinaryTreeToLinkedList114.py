# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def flatten(self, root: Optional[TreeNode]) -> None:
        """
        Do not return anything, modify root in-place instead.
        """
        
        def helper(node):
            if not node:
                return None

            # Recursively process left and right subtrees
            leftTail = helper(node.left)
            rightTail = helper(node.right)

            # If there's a left subtree, move it to the right
            if leftTail:
                leftTail.right = node.right  # Attach right subtree at leftTail's right
                node.right = node.left       # Move left subtree to right
                node.left = None             # Remove left reference

            # Return the last node of the flattened tree
            return rightTail or leftTail or node  

        helper(root)

            



        
