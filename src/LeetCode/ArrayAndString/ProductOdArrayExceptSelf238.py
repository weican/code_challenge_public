from typing import List


class Solution:
    def productExceptSelf(self, nums: List[int]) -> List[int]:
        
        output = [1] * len(nums)

        left = 1 
        for i in range(len(nums)):
            output[i] *= left
            left *= nums[i]
            
        right = 1
        for i in range(len(nums) -1, -1,-1):
            output[i] *= right
            right *= nums[i]
            
        print(output)
        
        
if __name__ == "__main__":
    s = Solution()
    res = s.productExceptSelf([1,2,3,4])
    print(res)