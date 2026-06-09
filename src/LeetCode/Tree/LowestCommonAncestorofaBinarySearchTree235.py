# Definition for a binary tree node.
class TreeNode:
    def __init__(self, x):
        self.val = x
        self.left = None
        self.right = None

class Solution:
    def lowestCommonAncestor(self, root: 'TreeNode', p: 'TreeNode', q: 'TreeNode') -> 'TreeNode':
        if not root:
            return None
        
        if p.val < root.val and q.val < root.val:
            return self.lowestCommonAncestor(root.left, p, q)

        if p.val > root.val and q.val > root.val:
            return self.lowestCommonAncestor(root.right, p, q)
        return root
    
#     什麼是最低共同祖先（LCA）？
# 定義：

# 在樹結構中，兩個節點 p 和 q 的最低共同祖先是同時包含 p 和 q 作為後代的最低層級的節點。

# 一個節點可以是它自己的祖先。

# 舉例：

# 如果 p 是 q 的父節點，那麼 p 就是 p 和 q 的最低共同祖先。

# 如果 p 和 q 位於樹的不同分支，則它們的最低共同祖先是它們的第一個共同父節點