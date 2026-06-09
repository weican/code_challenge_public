class Solution:
    def searchRange(self, nums: List[int], target: int) -> List[int]:
        def helper(nums, target, dir):
            l = 0
            r = len(nums) - 1
            res = -1
            while l <= r:
                mid = l + (r - l) //2
                if nums[mid] > target:
                    r = mid - 1
                elif nums[mid] < target:
                    l = mid + 1
                else:
                    res = mid
                    if dir == True:
                        r = mid -1
                    else:
                        l = mid + 1

            return res 
        first = helper(nums, target, True)
        last = helper(nums, target, False)

        return [first, last]

    