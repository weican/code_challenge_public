package LeetCode.ArrayAndString;

public class MissingNumber268 {
    /*
    Given an array containing n distinct numbers taken from 0, 1, 2, ..., n, find the one that is missing from the array.

Example 1:

Input: [3,0,1]
Output: 2
Example 2:

Input: [9,6,4,2,3,5,7,0,1]
Output: 8
Note:
Your algorithm should run in linear runtime complexity. Could you implement it using only constant extra space complexity?

我們可以用高斯函數算出總和  n * (n + 1) /2
然後減去已經出現的數，剩下就是解

     */
    public int missingNumber(int[] nums) {

        int missing = nums.length * (nums.length + 1) / 2;

        for (int num : nums) {
            missing -= num;
        }

        return missing;
    }

    /*
    Bit Manipulation [Accepted]
Intuition

We can harness the fact that XOR is its own inverse to find the missing element in linear time.

exmpale:

index 0 1 2 3
value 0 1 3 4

missing
=4∧(0∧0)∧(1∧1)∧(2∧3)∧(3∧4)
=(4∧4)∧(0∧0)∧(1∧1)∧(3∧3)∧2
=0∧0∧0∧0∧2
=2
​

     */
    public int missingNumber2(int[] nums) {

        int missing = nums.length;  //最大數
        for (int i = 0; i < nums.length; i++)
            missing ^= i ^ nums[i];
        return missing;


    }
}
