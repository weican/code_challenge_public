package LeetCode.Overlap;

/*
A rectangle is represented as a list [x1, y1, x2, y2], where (x1, y1) are the coordinates of its bottom-left corner,
and (x2, y2) are the coordinates of its top-right corner.

Two rectangles overlap if the area of their intersection is positive.
To be clear, two rectangles that only touch at the corner or edges do not overlap.

Given two (axis-aligned) rectangles, return whether they overlap.

Example 1:

Input: rec1 = [0,0,2,2], rec2 = [1,1,3,3]
Output: true
Example 2:

Input: rec1 = [0,0,1,1], rec2 = [1,0,2,1]
Output: false
Notes:

Both rectangles rec1 and rec2 are lists of 4 integers.
All coordinates in rectangles will be between -10^9 and 10^9.


Ans:
        ____
        | A |
        |___|
  ___     ____  _____
  |A |   |  B | | A |
  |__|   |____| |___|
        ____
       |  A |
       |____|
把rec2当做基准的一个矩形。把rec1跟rec2进行比较。

先判断不想交的情况：

rec1的x2小于rec2的x1；此时rec1在rec2的左边。
rec1的y2小于rec2的y1；此时rec1在rec2的下边。
rec2的x2小于rec1的x1；此时rec1在rec2的右边
rec2的y2小于rec1的y1；此时rec1在rec2的上边。

 we can check top, button, right, left which is overlap A and B

 */


public class RectangleOverlap836 {
    public boolean isRectangleOverlap(int[] rec1, int[] rec2) {

        int top = Math.max(rec1[0], rec2[0]);
        int bottom = Math.min(rec1[2], rec2[2]);
        int left = Math.max(rec1[1], rec2[1]);
        int right = Math.min(rec1[3], rec2[3]);
        //top 是左上角，所以 top < bottom
        return top < bottom && left < right;


    }

    public boolean isRectangleOverlap2(int[] rec1, int[] rec2) {

        //求不相交的線段
        boolean x1 = rec1[0] >= rec2[2]; //rec1 在rec2 的上方，因為bottom > top
        boolean y1 = rec1[1] >= rec2[3]; //rec1 在rec2 的右邊，rec1 left > rec2 right
        boolean x2 = rec1[2] <= rec2[0]; //rec1 在rec2 的下方
        boolean y2 = rec1[3] <= rec2[1]; //rec1 在rec2 的左邊
        boolean ans = x1 || y1 || x2 || y2;

        return !ans;
    }
}
