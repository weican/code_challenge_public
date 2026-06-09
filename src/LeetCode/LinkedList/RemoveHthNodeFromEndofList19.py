# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        d = ListNode(0, head)
        s = f = d

        for _ in range(n+1):
            f = f.next
        
        while f != None:
            f = f.next
            s = s.next

        s.next = s.next.next

        return d.next

# 為了正確定位指針fast，指針需要移動到第 N 個節點之前的節點之後一步slow。
# 因此，我們最初逐步移動，fast以便n + 1當到達fast末尾時，slow位於我們要刪除的節點之前。