from collections import deque
from typing import List

class Solution:
    def updateBoard(self, board: List[List[str]], click: List[int]) -> List[List[str]]:
        dir = [(-1,-1),(-1,0),(-1,1),
               (0,-1),         (0,1),
               (1,-1),(1,0),(1,1)]

        row, col = click
        if board[row][col] == 'M':
            board[row][col] = 'X'
            return board

        queue = deque()
        queue.append((row,col))
        
        while queue:
            r,c = queue.popleft()
            if board[r][c] != 'E':
                continue
            mineCount = 0
            for dr, dc in dir:
                nr, nc = r+dr, c+dc
                if 0 <= nr < len(board) and 0 <= nc < len(board[0]) and board[nr][nc] == 'M':
                    mineCount +=1
                    
            if mineCount > 0:
                board[r][c] = str(mineCount)
            else:
                board[r][c] = 'B'
                for dr, dc in dir:
                    nr, nc = r+dr, c+dc
                    if 0 <= nr < len(board) and 0 <= nc < len(board[0]):
                        queue.append((nr,nc))
                        
        return board
                
                
        
if __name__ == "__main__":
    solution = Solution()
    test_cases = [
        ([["E", "E", "E", "E", "E"], ["E", "E", "M", "E", "E"], ["E", "E", "E", "E", "E"], ["E", "E", "E", "E", "E"]], [3, 0]),
        ([["E", "E", "E", "E"], ["E", "M", "E", "E"], ["E", "E", "E", "E"], ["E", "E", "E", "E"]], [1, 2])
    ]
    
    for i, (board, click) in enumerate(test_cases, 1):
        result = solution.updateBoard(board, click)
        print(f"Test Case {i}: {result}")
