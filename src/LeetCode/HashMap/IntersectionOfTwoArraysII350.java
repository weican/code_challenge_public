package LeetCode.HashMap;

import java.util.*;

public class IntersectionOfTwoArraysII350 {
    /*
    Given two arrays, write a function to compute their intersection.

Example 1:

Input: nums1 = [1,2,2,1], nums2 = [2,2]
Output: [2,2]
Example 2:

Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
Output: [4,9]
Note:

Each element in the result should appear as many times as it shows in both arrays.
The result can be in any order.
Follow up:

What if the given array is already sorted? How would you optimize your algorithm?
What if nums1's size is small compared to nums2's size? Which algorithm is better?
What if elements of nums2 are stored on disk, and the memory is limited such that
you cannot load all elements into the memory at once?
     */
    /*
    https://leetcode.com/problems/intersection-of-two-arrays-ii/discuss/282372/Java-solution-with-all-3-follow-up-questions
    The first question is relatively easy, create a hashmap base on number frequency of nums1(whichever one is longer). Then for every element of nums2,
    look upon the hashmap. If we found an intersection, deduct by 1 to avoid duplicate.
     */
    public int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int num: nums1) {
            int freq = map.getOrDefault(num, 0);
            map.put(num, freq + 1);
        }

        List<Integer> list = new ArrayList<>();
        for(int num: nums2) {
            if(map.get(num) != null && map.get(num) > 0) {
                list.add(num);
                map.put(num, map.get(num) - 1);
            }
        }

        int[] ret = new int[list.size()];
        for(int i = 0; i < list.size(); i++) {
            ret[i] = list.get(i);
        }
        return ret;
    }
}
