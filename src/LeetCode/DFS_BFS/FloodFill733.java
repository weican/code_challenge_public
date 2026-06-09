package LeetCode.DFS_BFS;

import java.util.LinkedList;
import java.util.Queue;

public class FloodFill733 {


    //Time complexity: O(m*n), space complexity: O(1).
    // m is number of rows, n is number of columns.
    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        if (image[sr][sc] == newColor) return image;
        fill(image, sr, sc, image[sr][sc], newColor);
        return image;
    }

    private void fill(int[][] image, int sr, int sc, int color, int newColor) {
        if (    sr < 0 ||
                sr >= image.length ||
                sc < 0 ||
                sc >= image[0].length ||
                image[sr][sc] != color)
            return;

        image[sr][sc] = newColor;
        fill(image, sr + 1, sc, color, newColor);
        fill(image, sr - 1, sc, color, newColor);
        fill(image, sr, sc + 1, color, newColor);
        fill(image, sr, sc - 1, color, newColor);
    }


    public int[][] floodFillBFS(int[][] image, int sr, int sc, int newColor) {
        /*
        使用迭代的方式来实现，借助队列。队列中存放的是坐标，以数组形式表现，
        另外将四个方向用两个坐标数组来表示，x表示行的方向，y表示列的方向。
        在队列中判断四个方向的数据是否符合要求，不能越界并且要等于原始起点的值，将满足这些条件的坐标存入数组。
         */
        int currentColor = image[sr][sc];
        if(currentColor == newColor) return image;

        var queue = new LinkedList<int[]>();
        queue.offer(new int[] {sr,sc});
        int x[] = {1,-1,0,0};
        int y[] = {0,0,1,-1};

        while(!queue.isEmpty()) {
            int size = queue.size();
            for(int i = 0; i < size; i++) {
                int[] currentPos = queue.poll(); //
                int currentX = currentPos[0];
                int currentY = currentPos[1];
                image[currentX][currentY] = newColor;
                for(int index = 0; index < 4; index++) {  //checking right, left, top, button
                    int nx = x[index]+currentX;
                    int ny = y[index]+currentY;
                    if(nx >= image.length  // checking bound
                            || nx < 0
                            || ny >=image[0].length
                            || ny<0
                            || image[nx][ny] != currentColor)
                        continue;
                    queue.offer(new int[]{nx,ny}); //offer new position
                }
            }
        }
        return image;

    }

}
