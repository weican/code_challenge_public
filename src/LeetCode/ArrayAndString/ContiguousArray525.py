
import unittest
from typing import List



class Solution:
    def findMaxLength(self, nums: List[int]) -> int:
        index = {0: -1}
        maxL = 0
        count  = 0

        for i, n in enumerate(nums):
            count += 1 if n == 1 else -1
            print(count)

            if count in index:
                maxL = max(maxL, i - index[count])
            else:
                index[count] = i

        return maxL

class TestContiguousArray(unittest.TestCase):
    def setUp(self):
        self.solution = Solution()
        
    def test_unbalanced_array(self):
        nums = [0,1,1,1,1,1,0,0,0]
        self.assertEqual(self.solution.findMaxLength(nums), 4)
        
    # def test_basic_case(self):
    #     nums = [0,1]
    #     self.assertEqual(self.solution.findMaxLength(nums), 2)
        
    # def test_multiple_pairs(self):
    #     nums = [0,1,0,1]
    #     self.assertEqual(self.solution.findMaxLength(nums), 4)
        
    # def test_unbalanced_array(self):
    #     nums = [0,1,1,0,1,1,1,0]
    #     self.assertEqual(self.solution.findMaxLength(nums), 4)
        
    # def test_empty_array(self):
    #     nums = []
    #     self.assertEqual(self.solution.findMaxLength(nums), 0)
        
    # def test_single_element(self):
    #     nums = [0]
    #     self.assertEqual(self.solution.findMaxLength(nums), 0)

if __name__ == '__main__':
    unittest.main()
