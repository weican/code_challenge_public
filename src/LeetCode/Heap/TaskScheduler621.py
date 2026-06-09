import unittest
from collections import Counter, deque
import heapq
from typing import List

class Solution:
    def leastInterval(self, tasks: List[str], n: int) -> int:
        taksCount = Counter(tasks)
        maxheap = [-count for count in taksCount.values()]
        heapq.heapify(maxheap)
        
        d = deque()
        time = 0        
        
        while maxheap or d:
            time += 1
            
            if maxheap:
                count = heapq.heappop(maxheap) + 1
                if count:
                    d.append((count, time+ n))
                
            if d and d[0][1] == time:
                heapq.heappush(maxheap, d.popleft()[0])
                
        return time
                
class TestTaskScheduler(unittest.TestCase):
    def setUp(self):
        self.solution = Solution()
        
    def test_basic_case(self):
        tasks = ["A","A","A","B","B","B"]
        n = 2
        self.assertEqual(self.solution.leastInterval(tasks, n), 8)
        
    def test_no_cooling_time(self):
        tasks = ["A","A","A","B","B","B"]
        n = 0
        self.assertEqual(self.solution.leastInterval(tasks, n), 6)
        
    def test_single_task(self):
        tasks = ["A"]
        n = 2
        self.assertEqual(self.solution.leastInterval(tasks, n), 1)
        
    def test_different_tasks(self):
        tasks = ["A","B","C","D","E","F"]
        n = 2
        self.assertEqual(self.solution.leastInterval(tasks, n), 6)

if __name__ == '__main__':
    unittest.main()