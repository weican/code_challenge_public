package LeetCode.ArrayAndString;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class MajorityElement169 {
    /*
    Given an array of size n, find the majority element. The majority element is the element that appears more than ⌊ n/2 ⌋ times.

        You may assume that the array is non-empty and the majority element always exist in the array.

        Example 1:

        Input: [3,2,3]
        Output: 3

        Example 2:
        Input: [2,2,1,1,1,2,2]
        Output: 2

        1.這題我們可以用 排序後 length/2 也可以得到答案

        2.可以用HashMap來計數，且只要有任一個 > length/2 就回傳

        3.使用雙指標 並且設定一個 maxVote, 找到就+1 ，不是則 -1 如果 = 0 代表重新取值重新計算
     */


    public int majorityElement(int[] nums) {
        if(nums.length == 1) return nums[0];

        Map<Integer, Integer> map = new HashMap<>();
        Integer value = 0;
        for(int num : nums) {
            if(map.containsKey(num)) {
                value = map.get(num);
                value++;
                if(value > nums.length /2) {
                    value = num;
                    break;
                }
                map.put(num, value);
            } else {
                map.put(num, 1);
            }
        }
        return value;
    }

    public int majorityElement2(int[] nums) {
        //3.使用雙指標 並且設定一個 maxVote, 找到就+1 ，不是則 -1 如果 = 0 代表重新取值重新計算
        if (nums == null || nums.length == 0) {
            return 0;
        }
        int maxVotes = 0;
        int id = 0;
        for (int i = 0; i < nums.length; i++) {
            if (maxVotes == 0) {
                id = nums[i];
            }
            if (nums[i] == id) {
                maxVotes++;
            } else {
                maxVotes--;
            }
        }
        return maxVotes >= 1 ? id : -1;

    }
}
