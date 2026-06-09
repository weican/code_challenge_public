"""
702. Search in a Sorted Array of Unknown Size
give me question and answer
Description:
You are given an API interface ArrayReader with a method get(index) that returns the value at the given index of a sorted array or Integer.MAX_VALUE (2^31 - 1) if the index is out of bounds. The array is sorted in ascending order, contains unique integers, and its size is unknown. You need to find the index of a target value in the array. If the target is not found, return -1.
Constraints:

The array is sorted in ascending order.
All integers in the array are unique.
-10^9 <= target, ArrayReader.get(index) <= 10^9.
ArrayReader.get(index) returns 2^31 - 1 (i.e., Integer.MAX_VALUE) if the index is out of bounds.
The array size is unknown but finite.
You must write an algorithm with O(log n) time complexity, where n is the array's length.

Example 1:
textInput: array = [-1,0,3,5,9,12], target = 9
Output: 4
Explanation: 9 exists in the array at index 4.
Example 2:
textInput: array = [-1,0,3,5,9,12], target = 2
Output: -1
Explanation: 2 does not exist in the array, so return -1.
"""

class ArrayReader:
    def __init__(self, arr):
        self.arr = arr
    
    def get(self, index: int) -> int:
        # Return 2^31 - 1 if index is out of bounds
        if index < 0 or index >= len(self.arr):
            return 2**31 - 1
        return self.arr[index]
    
class Solution:
    def search(self, reader: 'ArrayReader', target: int) -> int:
        return 0
    
# Test cases
def run_tests():
    # Test Case 1: Target exists in the array
    arr1 = [-1, 0, 3, 5, 9, 12]
    reader1 = ArrayReader(arr1)
    solution = Solution()
    target1 = 9
    result1 = solution.search(reader1, target1)
    print(f"Test 1: Array = {arr1}, Target = {target1}, Output = {result1}, Expected = 4")
    assert result1 == 4, f"Test 1 failed: expected 4, got {result1}"

    # Test Case 2: Target does not exist in the array
    arr2 = [-1, 0, 3, 5, 9, 12]
    reader2 = ArrayReader(arr2)
    target2 = 2
    result2 = solution.search(reader2, target2)
    print(f"Test 2: Array = {arr2}, Target = {target2}, Output = {result2}, Expected = -1")
    assert result2 == -1, f"Test 2 failed: expected -1, got {result2}"

    # Test Case 3: Single element array, target exists
    arr3 = [5]
    reader3 = ArrayReader(arr3)
    target3 = 5
    result3 = solution.search(reader3, target3)
    print(f"Test 3: Array = {arr3}, Target = {target3}, Output = {result3}, Expected = 0")
    assert result3 == 0, f"Test 3 failed: expected 0, got {result3}"

    # Test Case 4: Single element array, target does not exist
    arr4 = [5]
    reader4 = ArrayReader(arr4)
    target4 = 6
    result4 = solution.search(reader4, target4)
    print(f"Test 4: Array = {arr4}, Target = {target4}, Output = {result4}, Expected = -1")
    assert result4 == -1, f"Test 4 failed: expected -1, got {result4}"

    # Test Case 5: Large array, target at the end
    arr5 = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
    reader5 = ArrayReader(arr5)
    target5 = 10
    result5 = solution.search(reader5, target5)
    print(f"Test 5: Array = {arr5}, Target = {target5}, Output = {result5}, Expected = 9")
    assert result5 == 9, f"Test 5 failed: expected 9, got {result5}"

    print("All test cases passed!")

# Run the tests
run_tests()
                
            


"""
        left = 0
        right = 1
        MAX_INT = 2**31 - 1
        
        while reader.get(right) != MAX_INT and reader.get(right) < target:
            left = right
            right *= 2
            
        while left <= right:
            mid = left + (right - left) //2
            value = reader.get(mid)
            
            if value == target:
                return mid
            elif value == MAX_INT or value > target:
                right = mid - 1
            else:
                left = mid + 1
                
        return -1
    
"""