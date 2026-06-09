import heapq
from typing import List


class Solution:
    def findKthLargest(self, nums: List[int], k: int) -> int:
        heap = []

        for num in nums:
            heapq.heappush(heap,num)
            if len(heap) > k:
                heapq.heappop(heap)

        return heap[0]
    

if __name__ == "__main__":
    s = Solution()
    print(s.findKthLargest([3,2,1,5,6,4],2))