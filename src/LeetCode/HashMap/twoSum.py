from typing import List

class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        hashMap = {}
        for i in range(len(nums)):
            if target - nums[i] in hashMap:
                print(target ," - ", nums[i], " = ", target - nums[i])
                return [hashMap[target - nums[i]], i]
            hashMap[nums[i]] = i
            print(hashMap)
        return [-1, -1]

# Add test cases
if __name__ == "__main__":
    solution = Solution() 
    
    # Test case 2: Different numbers
    nums2 = [3, 2, 1, 4, 8]
    target2 = 6
    print(f"Test 2: nums = {nums2}, target = {target2}")
    print(f"Result: {solution.twoSum(nums2, target2)}")  # Expected: [1, 2]
    
    nums2.sort(reverse= True)
    print(nums2)
     