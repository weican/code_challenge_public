from typing import List


class Solution:
    def maxSubArray(self, nums: List[int]) -> int:
    # 初始化 maxCurrent 和 maxGlobal 為陣列的第一個元素
        maxCurrent = maxGlobal = nums[0]
        
        # 從第二個元素開始遍歷陣列
        for i in range(1, len(nums)):
            # 更新 maxCurrent：決定是否從當前元素開始新的子陣列，或加入之前的子陣列
            maxCurrent = max(nums[i], maxCurrent + nums[i])
            
            # 更新 maxGlobal：檢查是否需要更新全局最大值
            if maxCurrent > maxGlobal:
                maxGlobal = maxCurrent
        
        # 返回全局最大值
        return maxGlobal