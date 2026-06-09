from typing import List
from collections import deque

def orangesRotting(grid: List[List[int]]) -> int:
    queue = deque()
    m = len(grid)
    n = len(grid)
    
    for i in range(grid):
        for j in range(grid[0]):
            if grid[i][j] == 2:
                queue.append((i,j))
                
    dirs = [(1,0),(-1,0),(0,1),(0,-1)]
    
    step = 0
    while queue:
        size = len(queue)
        for _ in range(size):
            point = queue.popleft()
            for dir in dirs:
                x, y = point[0]+dir[0], point[1]+dir[1]
                if 0 <= x < m and 0 <= y < n and grid[x][y] == 1:
                    grid[x][y] = 2
                    queue.append((x,y))
        step+=1            
        
    for i in range(grid):
        for j in range(grid[0]):
            if grid[i][j] == 1:
                return -1
            
    return step - 1 if step else 0

                
                
    