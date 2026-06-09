from typing import List
import unittest


class Solution:
    def subarraySum(self, nums: List[int], k: int) -> int:
        count = 0
        prefix_sum = 0
        prefix_map = {0: 1}

        for num in nums:
            prefix_sum += num
            if prefix_sum - k in prefix_map:
                count += prefix_map[prefix_sum-k]
            prefix_map[prefix_sum] = prefix_map.get(prefix_sum, 0) + 1    

        return count

class testSolution(unittest.TestCase):
    def setUp(self):
        self.solution = Solution()
        
    def test_case(self):
        # self.assertEqual(self.solution.subarraySum([1,1,1], 2), 2)
        self.assertEqual(self.solution.subarraySum([1,2,3], 3), 2)
        # self.assertEqual(self.solution.subarraySum([1], 1), 1)
        # self.assertEqual(self.solution.subarraySum([-1,-1,1], 0), 1)
        
if __name__ == "__main__":
    unittest.main()
