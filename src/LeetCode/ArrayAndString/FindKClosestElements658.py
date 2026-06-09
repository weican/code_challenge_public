from typing import List


class Solution:
    def findClosestElements(self, arr: List[int], k: int, x: int) -> List[int]:
        l = 0
        r = len(arr) -1
        # 當範圍內的元素數量多於 k 時，繼續縮小範圍
        while r - l + 1 > k:
            # 比較 left 和 right 指向的元素與 x 的差值
            if abs(arr[l] - x) > abs(arr[r] - x):
                # 如果 left 的元素離 x 更遠，則移動 left 指針向右
                l+=1
            else:
                r-=1
        # 返回從 left 到 right 的子陣列
        return arr[l:r+1]
    
    def findClosestElements1(self, arr: List[int], k: int, x: int) -> List[int]:
        
        nums = [10, 3, 15, 7, 20]
        # nums = [-4, -2, 5, 1, -7]
        target = 1
        sorted_nums = sorted(nums, key=lambda x: (abs(x - target), x))
        print(sorted_nums)
        
        arr.sort(key = lambda i: (abs(i - x), x))
        # print(arr)

        res = arr[:k]

        return sorted(res)
if __name__ == "__main__":
    s = Solution()
    res = s.findClosestElements1([1,1,2,3,4,5],4, 1)
    print(res)
    
#     具體要求：
# 輸入：

# 一個已排序的整數陣列 arr。

# 一個整數 k，表示需要返回的元素數量。

# 一個整數 x，表示目標值。

# 輸出：

# 一個包含 k 個元素的子陣列，這些元素是原陣列中最接近 x 的元素。

# 返回的子陣列必須是升序排列的。

# 接近的定義：

# 元素的接近程度由它們與 x 的絕對差值決定。

# 如果兩個元素與 x 的差值相同，則較小的元素被視為更接近。