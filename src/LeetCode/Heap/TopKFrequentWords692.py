from collections import Counter
import heapq
from typing import List

import unittest


class Solution:
    def topKFrequent(self, words: List[str], k: int) -> List[str]:
        # Step 1: 計算每個單詞的頻率
        word_count = Counter(words)  # 字典 { word: count }

        # Step 2: 建立 Min Heap (因為 heapq 預設是 Min Heap)
        minHeap = []
        for word, freq in word_count.items():
            heapq.heappush(minHeap, (-freq, word))  # 頻率取負數，來模擬 Max Heap
        
        # Step 3: 取出 Top K 項
        return [heapq.heappop(minHeap)[1] for _ in range(k)]

        
            
            

class TestTopKFrequentWords(unittest.TestCase):
    def setUp(self):
        self.solution = Solution()
        
    def test_basic_case(self):
        words = ["i","love","leetcode","i","love","coding"]
        k = 2
        self.assertEqual(self.solution.topKFrequent(words, k), ["i","love"])
        
    def test_frequency_tie(self):
        words = ["the","day","is","sunny","the","the","the","sunny","is","is"]
        k = 4
        self.assertEqual(self.solution.topKFrequent(words, k), ["the","is","sunny","day"])
        
    def test_single_word(self):
        words = ["hello"]
        k = 1
        self.assertEqual(self.solution.topKFrequent(words, k), ["hello"])
        
    def test_all_unique(self):
        words = ["a","b","c"]
        k = 3
        self.assertEqual(self.solution.topKFrequent(words, k), ["a","b","c"])

if __name__ == '__main__':
    unittest.main()
