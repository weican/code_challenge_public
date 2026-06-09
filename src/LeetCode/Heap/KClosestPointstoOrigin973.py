import heapq
from typing import List


class Solution:
#     思路：

# 用 最小堆（Min Heap） 儲存 K 個最近的點。
# heapq.nsmallest() 幫助我們快速取出 前 K 個最小的點。
# 時間複雜度：

# 建立 heap：O(n)
# 取出最小的 K 個元素：O(n log K)
# 總共 O(n log K)
    def kClosest(self, points: List[List[int]], k: int) -> List[List[int]]:
        return heapq.nsmallest(k, points, key=lambda p: p[0]**2 + p[1]**2)
    
#     思路

# 我們用 最大堆（Max Heap） 儲存 K 個點。
# 只有當 新點比目前最大值更小 時，才加入 heap，確保 heap 的大小維持在 K。
# 時間複雜度：

# O(n log K)（因為 heap 只存 K 個元素，比 O(n log n) 更快）。
    def kClosest2(self, points: List[List[int]], k: int) -> List[List[int]]:
        maxHeap = []
        
        for x, y in points:
            dist = -(x**2+ y**2)
            if len(maxHeap) < k:
                heapq.heappush(maxHeap, (dist, x, y))
            else:
                heapq.heappushpop(maxHeap, (dist, x,y))
                
        return [[x,y] for _, x, y in maxHeap]

import unittest
class TestKClosestPoints(unittest.TestCase):
    def setUp(self):
        self.solution = Solution()
        
    def test_basic_case(self):
        points = [[1,3],[-2,2]]
        k = 1
        self.assertEqual(self.solution.kClosest(points, k), [[-2,2]])
        
    def test_multiple_same_distance(self):
        points = [[3,3],[5,-1],[-2,4]]
        k = 2
        result = self.solution.kClosest(points, k)
        self.assertEqual(len(result), 2)
        self.assertTrue([3,3] in result)
        self.assertTrue([-2,4] in result)
        
    def test_k_equals_length(self):
        points = [[1,1],[2,2],[3,3]]
        k = 3
        self.assertEqual(self.solution.kClosest(points, k), [[1,1],[2,2],[3,3]])
        
        
    def test_basic_case_kClosest2(self):
        points = [[1,3],[-2,2]]
        k = 1
        self.assertEqual(self.solution.kClosest2(points, k), [[-2,2]])
        
    def test_multiple_same_distance_kClosest2(self):
        points = [[3,3],[5,-1],[-2,4]]
        k = 2
        result = self.solution.kClosest2(points, k)
        self.assertEqual(len(result), 2)
        self.assertTrue([3,3] in result)
        self.assertTrue([-2,4] in result)
        
    def test_k_equals_length_kClosest2(self):
        points = [[1,1],[2,2],[3,3]]
        k = 3
        self.assertEqual(self.solution.kClosest2(points, k), [[1,1],[2,2],[3,3]])


if __name__ == '__main__':
    unittest.main()