# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None

class Solution:
    def hasCycle(self, head: Optional[ListNode]) -> bool:
        l = s = head

        while not s.next and not s.next.next:
            s = s.next.next
            l = l.next

            if s == l:
                return True
        return False
