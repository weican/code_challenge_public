package LeetCode.ArrayAndString;

import java.util.Set;
import java.util.TreeSet;

public class ContainsDuplicateIII220 {
    /*
    Given an array of integers, find out whether there are two distinct indices i and j in the array
    such that the absolute difference between nums[i] and nums[j] is at most t and
    the absolute difference between i and j is at most k.

Example 1:

Input: nums = [1,2,3,1], k = 3, t = 0
Output: true
Example 2:

Input: nums = [1,0,1,1], k = 1, t = 2
Output: true
Example 3:

Input: nums = [1,5,9,1,5,9], k = 2, t = 3
Output: false

TreeSet 可以進用hashset 與排序的特性去找出小於或大於的值
floor()方法返set中小于等于给定元素的最大元素；如果不存在这样的元素，则返回 null。

ceiling()方法返回set中大于等于给定元素的最小元素；如果不存在这样的元素，则返回 null。


第二种方法是使用桶排序算法  http://zyy1217.com/2016/08/18/leetcode220/

假定把数组元素分到多个桶中，这里桶需要设置为合理的大小。使得相差t的元素一定会映射到同一个桶或者相邻的桶中。

例如，桶的大小是3，这样0，1，2就映射到同一个桶中。
当t=3时，0和3被视作重复元素，但他们处于相邻的桶中。

因此，我们需要设置合理的桶的大小 ，通常设置为t或者t+1。这里我们设置为t+1，以避免考虑t=0的情况。(注意：t=0时，该问题退化为Contains Duplicate II)这样每个元素就被映射到第n/(t+1)个桶中。

这样，判断两个元素大小相差t的话，我们仅需要考虑以下两种情况：

这两个元素是否在同一个桶中
这两个元素是否在相邻桶中，且大小相差小于等于t
     */
    public boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {

        TreeSet<Integer> bst = new TreeSet<>();

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            Integer floor = bst.floor(num);
            Integer ceiling = bst.ceiling(num);
            if( (floor != null && num <= floor+t) || ceiling != null && num >= ceiling-t) {
                return true;
            }
            bst.add(num);
            if(i >= k)
                bst.remove(nums[i-k]);
        }

        return false;

    }

}
