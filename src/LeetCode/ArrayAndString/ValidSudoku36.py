class Solution:
    def isValidSudoku(self, board: List[List[str]]) -> bool:

        for r in range(9):        # 遍歷每一行
            for c in range(9):    # 遍歷每一列
                num = board[r][c] # 取出當前格子的數字
                if num == ".":    # 如果是空格則跳過
                    continue

                # 計算當前數字屬於哪個 3×3 小方格
                box_index = (r // 3) * 3 + (c // 3)

                # 如果數字已經出現在該行、該列或該 3×3 區塊，則返回 False
                if num in row_set[r] or num in col_set[c] or num in box_set[box_index]:
                    return False
                
                # 如果沒有重複，則將數字加入對應的集合
                row_set[r].add(num)
                col_set[c].add(num)
                box_set[box_index].add(num)
