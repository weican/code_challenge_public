class Solution:
    def sortColors(self, nums: List[int]) -> None:
        """
        Do not return anything, modify nums in-place instead.
        """
        l = 0
        r = len(nums) -1
        curr = 0

        while curr <= r:
            if nums[curr] == 2:
                tmp = nums[r]
                nums[r] = nums[curr]
                nums[curr] = tmp
                r-=1
            elif nums[curr] == 0:
                tmp = nums[l]
                nums[l] = nums[curr]
                nums[curr] = tmp
                l+=1
                curr+=1
            else:
                curr += 1
