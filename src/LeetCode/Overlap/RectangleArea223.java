package LeetCode.Overlap;

public class RectangleArea223 {
    /*
    Find the total area covered by two rectilinear rectangles in a 2D plane.

Each rectangle is defined by its bottom left corner and top right corner as shown in the figure.
     */
    /*
    这道题不算一道很难的题，但博主还是花了很久才做出来，刚开始尝试找出所以有重叠的情况，
    发现有很多种情况，很麻烦。后来换了一种思路，尝试先找出所有的不相交的情况，
    只有四种，一个矩形在另一个的上下左右四个位置不重叠，这四种情况下返回两个矩形面积之和。
    其他所有情况下两个矩形是有交集的，这时候只要算出长和宽，即可求出交集区域的大小，
    然后从两个矩型面积之和中减去交集面积就是最终答案。求交集区域的长和宽也不难，
    由于交集都是在中间，所以横边的左端点是两个矩形左顶点横坐标的较大值，
    右端点是两个矩形右顶点的较小值，同理，竖边的下端点是两个矩形下顶点纵坐标的较大值，
    上端点是两个矩形上顶点纵坐标的较小值。之前是可以直接将 sum1 和 sum2 加起来的，
    可以后来OJ搞了些恶心的 test case，使得直接把 sum1 和 sum2 相加会溢出，所以只好分开了，
    若两个矩形有重叠，
    那么返回的时候也不能让 sum1 和 sum2 直接相加，中间一定要先减去重叠部分才行，代码如下：
     */
    public int computeArea(int A, int B, int C, int D, int E, int F, int G, int H) {
        int sum1 = 0;
        int sum2 = 0;
        sum1 =  (C - A) * (D - B);
        sum2 =  (G - E) * (H - F);
        if(A > G || B > H || C < E || D < F)
            return sum1 + sum2;
        //min - max = -value
        // -value * -value = +value
        return sum1 - ((Math.min(G,C) - Math.max(A,E)) * (Math.min(D,H) - Math.max(B,F))) + sum2;
    }
}
