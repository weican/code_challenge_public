from typing import Counter, List


class Solution:
    def findLonely(self, nums: List[int]) -> List[int]:
        count = Counter(nums)

        res = []
        for num in nums:
            if count[num] == 1 and not count[num - 1] and not count[num+1]:
                res.append(num)

        return res