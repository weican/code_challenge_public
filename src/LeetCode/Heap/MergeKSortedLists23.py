import heapq
from typing import List, Optional

# Definition for singly-linked list.
class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next
class Solution:
    def mergeKLists(self, lists: List[Optional[ListNode]]) -> Optional[ListNode]:
        if not lists:
            return None

        heap = []
        for i in range(len(lists)):  # 用索引來遍歷
            if lists[i]:
                heapq.heappush(heap, (lists[i].val, i, lists[i]))  # 使用索引 i 替代 enumerate
        
        # for i, l in enumerate(lists):
        #     if l:
        #         heapq.heappush(heap, (l.val, i, l))
        print(heap)
        
        dummy = ListNode(0)
        curr = dummy

        while heap:
            val, i, node = heapq.heappop(heap)
            curr.next = node
            curr = curr.next
            if node.next:
                heapq.heappush(heap, (node.next.val, i, node.next))

        return dummy.next

if __name__ == "__main__":
    s = Solution()
    res = s.mergeKLists([[1,4,5],[1,3,4],[2,6]])
    print(res)