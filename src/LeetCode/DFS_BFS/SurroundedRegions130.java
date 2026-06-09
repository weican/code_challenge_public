package LeetCode.DFS_BFS;

public class SurroundedRegions130 {
    /*
    Given a 2D board containing 'X' and 'O' (the letter O), capture all regions
    surrounded by 'X'.

A region is captured by flipping all 'O's into 'X's in that surrounded region.

Example:

X X X X
X O O X
X X O X
X O X X
After running your function, the board should be:

X X X X
X X X X
X X X X
X O X X

Explanation:

Surrounded regions shouldn’t be on the border, which means that any 'O' on the border of the board are not flipped to 'X'.
Any 'O' that is not on the border and it is not connected to an 'O' on the border will be
 flipped to 'X'. Two cells are connected if they are adjacent cells connected horizontally or vertically.
     */
    /*
    这是道关于 XXOO 的题，有点像围棋，将包住的O都变成X，但不同的是边缘的O不算被包围，跟之前那道 Number of Islands 很类似，都可以用 DFS 来解。
    刚开始我的思路是 DFS 遍历中间的O，如果没有到达边缘，都变成X，如果到达了边缘，将之前变成X的再变回来。但是这样做非常的不方便，
    在网上看到大家普遍的做法是扫矩阵的四条边，如果有O，则用 DFS 遍历，
    将所有连着的O都变成另一个字符，比如 $，这样剩下的O都是被包围的，然后将这些O变成X，把$变回O就行了。代码如下：
     */
    public void solve(char[][] board) {
        if(board.length == 0 || board[0].length == 0)
            return;
        if(board.length < 2 || board[0].length < 2)
            return;

        int m = board.length, n = board[0].length;
        //Any 'O' connected to a boundary can't be turned to 'X', so ...
        //Start from first and last column, turn 'O' to '*'.
        for(int i = 0; i < m; i++) {
            if(board[i][0] == 'O')
                boundaryDFS(board, i, 0);
            if(board[i][n-1] == 'O')
                boundaryDFS(board, i, n-1);
        }
        //Start from first and last row, turn '0' to '*'
        for(int j = 0; j < n; j++) {
            if(board[0][j] == 'O')
                boundaryDFS(board, 0, j);
            if(board[m-1][j] == 'O')
                boundaryDFS(board, m-1, j);
        }
        //post-prcessing, turn 'O' to 'X', '*' back to 'O', keep 'X' intact.
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(board[i][j] == 'O') {
                    board[i][j] = 'X';
                } else if(board[i][j] == '*'){
                    board[i][j] = 'O';
                }
            }
        }


    }
    //Use DFS algo to turn internal however boundary-connected 'O' to '*';
    private void boundaryDFS(char[][] board, int i, int j) {
        if(i < 0 || i > board.length -1 || j < 0 || j > board[0].length -1) {
            return;
        }

        if(board[i][j] == 'O')
            board[i][j] = '*';
        if(i > 1 && board[i-1][j] == 'O')
            boundaryDFS(board, i -1, j);
        if(i < board.length - 2 && board[i+1][j] == 'O')
            boundaryDFS(board, i + 1, j);
        if(j > 1 && board[i][j-1] == 'O')
            boundaryDFS(board, i, j -1);
        if(j < board[i].length - 2 && board[i][j+1] == 'O' )
            boundaryDFS(board, i, j+ 1);
    }
}
