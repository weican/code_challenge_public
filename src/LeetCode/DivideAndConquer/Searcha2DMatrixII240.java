package LeetCode.DivideAndConquer;

public class Searcha2DMatrixII240 {
    /*
    Write an efficient algorithm that searches for a value in an m x n matrix.
    This matrix has the following properties:

Integers in each row are sorted in ascending from left to right.
Integers in each column are sorted in ascending from top to bottom.
Example:

Consider the following matrix:

[
  [1,   4,  7, 11, 15],
  [2,   5,  8, 12, 19],
  [3,   6,  9, 16, 22],
  [10, 13, 14, 17, 24],
  [18, 21, 23, 26, 30]
]
Given target = 5, return true.

Given target = 20, return false.
     */
    /*
    还有一种方法就是采用分值的思想。以题目给出矩阵为例，查找数字5。仔细观察矩阵，最右上角的数字为15，由于矩阵是列递增，所以数字5不可能在最右侧15这一列，我们便可将这一列不予考虑，将范围缩减了一列。
　　
　　　　　　　　　　　　　[1, 　　4, 　　7, 　11]
　　　　　　　　　　　　　[2, 　　5, 　　8, 　12]
　　　　　　　　　　　　　[3, 　　6, 　　9, 　16]
　　　　　　　　　　　　　[10, 　13, 　14, 　17]
　　　　　　　　　　　　　[18, 　21, 　23, 　26]

　　再判断数字11，同样11>511>5，又缩减一列。数字７同样小于５，在缩减一列，那么现在的矩阵变为：
　　 　　　　　　　　　　　[1, 　　4,]
　　　　　　　　　　　　　[2, 　　5]
　　　　　　　　　　　　　[3, 　　6]
　　　　　　　　　　　　　[10, 　13]
　　　　　　　　　　　　　[18, 　21]
　　判断数字４时，由于5>45>4，目标值肯定不在4所在的行，去点这一行，在进行判断。
　　　　　　　　　　　　　[2, 　　5]
　　　　　　　　　　　　　[3, 　　6]
　　　　　　　　　　　　　[10, 　13]
　　　　　　　　　　　　　[18, 　21]
　Okay，判断数字5，找到目标值返回。
　
————————————————
版权声明：本文为CSDN博主「jeanphorn」的原创文章，遵循 CC 4.0 BY-SA 版权协议，转载请附上原文出处链接及本声明。
原文链接：https://blog.csdn.net/Jeanphorn/article/details/47028041
     */
    public boolean searchMatrix(int[][] matrix, int target) {

        if(matrix.length == 0 || matrix[0].length == 0) return false;

        int start = 0;
        int end = matrix[0].length-1;

        while(start < matrix.length && end >= 0) {
            int val = matrix[start][end];
            if(val == target)
                return true;
            else if(val < target) {
                start++;
            } else {
                end--;
            }
        }

        return false;
    }

}
