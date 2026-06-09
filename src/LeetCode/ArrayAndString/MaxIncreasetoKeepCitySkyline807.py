from typing import List


class Solution:
    def maxIncreaseKeepingSkyline(self, grid: List[List[int]]) -> int:
        rowMax = [max(row) for row in grid]
        colMax = [max(col) for col in zip(*grid)]
        
        total = 0
        for i in range(len(grid)):
            for j in range(len(grid[0])):
                total += min(rowMax[i], colMax[j]) - grid[i][j]
                     
        return total
        
if __name__ == "__main__":
    solution = Solution() 
    
    res = solution.maxIncreaseKeepingSkyline([[3, 0, 8, 4], [2, 4, 5, 7], [9, 2, 6, 3], [0, 3, 1, 0]])
    print(res)
    
    