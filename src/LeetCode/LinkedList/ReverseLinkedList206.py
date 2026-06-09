from typing import Optional
import unittest

class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next
        
class Solution:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        p = None
        curr = head

        while curr:
            next_code = curr.next
            curr.next = p

            p = curr
            curr = next_code
        
        return p
    
class TestReverestedList(unittest.TestCase):
    def listToArray(slef, head):
        res = []
        while head:
            res.append(head.val)
            head = head.next
        return res
    def array_to_list(self, arr):
        """Helper function to convert Python list to linked list"""
        if not arr:
            return None
        head = ListNode(arr[0])
        current = head
        for val in arr[1:]:
            current.next = ListNode(val)
            current = current.next
        return head
    def testLinkedList(self):
        head = self.array_to_list([1,2,3])
        s = Solution()
        reversedHead = s.reverseList(head)
        self.assertEqual(self.listToArray(reversedHead), [3,2,1])
    def testEmpty(self):
        s = Solution()
        reversedHead = s.reverseList([])
        self.assertEqual(self.listToArray(reversedHead), [])
        

if __name__ == "__main__":
    path = [2, 3, 6]
    res = []

    # Append `path` directly (without copying)
    res.append(path[:])

    print("res after appending:", res)

    # Modify `path`
    path.append(7)
    print("path after modification:", path)
    print("res after modifying path:", res)
    unittest.main()
