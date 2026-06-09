class Solution:
    def sortedSquares(self, nums: List[int]) -> List[int]:
        i = 0
        while i < len(nums):
            nums[i] = abs(nums[i])**2
            i+=1
        
        return sorted(nums)
