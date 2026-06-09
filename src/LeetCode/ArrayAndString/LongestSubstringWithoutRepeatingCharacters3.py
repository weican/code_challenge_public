from typing import Counter
import unittest


class Solution:
    def lengthOfLongestSubstring(self, s: str) -> int:
        charSet = set()
        l = 0
        r = len(s) - 1
        subMax = 0
        p = "abcbb"
        p_count = Counter(p)
        print(p_count)

        for r in range(len(s)):
            while s[r] in charSet:
                charSet.remove(s[l])
                l += 1
            charSet.add(s[r])
            subMax = max(subMax, r - l+1)
        
        return subMax

# class testSolution(unittest.TestCase):
#     def setUp(self):
#         self.soultion = Solution()
        
#     def test_case(self):
#         self.assertEqual(self.soultion.lengthOfLongestSubstring("aabb"), 2)
#         self.assertEqual(self.soultion.lengthOfLongestSubstring("bbbb"), 1)
#         self.assertEqual(self.soultion.lengthOfLongestSubstring(""), 0)
#         self.assertEqual(self.soultion.lengthOfLongestSubstring("123"), 3)
        
        
# if __name__ == "__main__":
#     unittest.main()
    
class testSoluction(unittest.TestCase):
    def setUp(self):
        self.s = Solution()
    
    def testCode(self):
        self.assertEqual(self.s.lengthOfLongestSubstring("bbbb"),1)
        
if __name__ == "__main__":
    unittest.main()
    