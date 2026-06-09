package LeetCode.Sort;

public class SortColors75 {
    /*
    Given an array with n objects colored red, white or blue, sort them in-place so that objects of the same color are adjacent,
    with the colors in the order red, white and blue.

Here, we will use the integers 0, 1, and 2 to represent the color red, white, and blue respectively.

Note: You are not suppose to use the library's sort function for this problem.

Example:

Input: [2,0,2,1,1,0]
Output: [0,0,1,1,2,2]
Follow up:

A rather straight forward solution is a two-pass algorithm using counting sort.
First, iterate the array counting number of 0's, 1's, and 2's, then overwrite array with total number of 0's, then 1's and
followed by 2's.
Could you come up with a one-pass algorithm using only constant space?
     */
    /*
     * http://www.cnblogs.com/ganganloveu/p/3703746.html
     * 这个可以采用一遍扫描即可成功排序，类似快排
     * 设置两个index，left记录第一个1的位置，left左边为0，
     * right记录第一个非2的位置，right右边为2.
     * 然后使用i从头到尾扫一遍，直到与right相遇。
     * i遇到0就换到左边去，遇到2就换到右边去，遇到1就跳过。
     * 需要注意的是：由于left记录第一个1的位置，因此A[left]与A[i]交换后，A[left]为0,A[i]为1，因此i++；
     * 而right记录第一个非2的位置，可能为0或1，因此A[right]与A[i]交换后，A[right]为2,A[i]为0或1，i不能前进，要后续判断。
     *
     *
     * */
    public void sortColors(int[] nums) {

        // two pointer
        int right = nums.length - 1;  //後方掃描
        int left = 0;  //前方掃描

        for(int i = 0; i <= right;) {  //0 放前面， 1不動 2放後面

            if(nums[i] == 0) { // swap 0
                swap(nums, i, left);
                left++;
                i++;
            } else if(nums[i] == 1) {  //swap 1
                i++;
            } else {
                swap(nums, i , right);
                right--;
            }


        }
    }

    //2-pass is essentially counting sort
    //https://www.youtube.com/watch?v=7zuGmKfUt7s
    public void sortColors2(int[] nums) {
        int zero = 0;
        int one = 0;
        for(int num : nums) {
            switch(num) {
                case 0: zero++; break;
                case 1: one++; break;
            }
        }


        for(int i = 0; i < nums.length; i++) {

            if(i < zero)
                nums[i] = 0;
            else if(i < zero + one)
                nums[i] = 1;
            else nums[i] = 2;

        }


    }

    private  void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }



}
