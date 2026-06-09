package LeetCode.BinrarySearch;

public class SearchA2DMatrix74 {
    /*
    Write an efficient algorithm that searches for a value in an m x n matrix. This matrix has the following properties:
Integers in each row are sorted from left to right.
The first integer of each row is greater than the last integer of the previous row.
For example,
Consider the following matrix:
[
  [1,   3,  5,  7],
  [10, 11, 16, 20],
  [23, 30, 34, 50]
]
Given target = 3, return true.

     */

    /*
    方法是从右上角向左下角进行遍历，根据比较的大小决定向下还是向左查找。
    OR
    这道题也可以使用一次二分查找法，如果我们按S型遍历该二维数组，
    可以得到一个有序的一维数组，只需要用一次二分查找法，而关键就在于坐标的转换，
    如何把二维坐标和一维坐标转换是关键点，把一个长度为n的一维数组转化为 m*n 的二维数组 (m*n = n)后，
    那么原一维数组中下标为i的元素将出现在二维数组中的 [i/n][i%n] 的位置，
    有了这一点，代码很好写出来了：
     */

    public boolean searchMatrix(int[][] matrix, int target) {

        if(matrix.length == 0) return false;

        int rowLen = matrix.length;
        int columnLen = matrix[0].length;

        int first = 0;
        int end = rowLen * columnLen;

        while (first < end) {
            int mid = first + (end - first) / 2;
            int value = matrix[mid/columnLen][mid%columnLen];
            System.out.println(value);
            if(value == target)
                return true;
            else if(value < target)
                first = mid + 1;
            else end = mid;

        }

        return false;
    }
}
