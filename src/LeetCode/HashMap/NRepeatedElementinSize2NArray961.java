package LeetCode.HashMap;

import java.util.HashMap;

public class NRepeatedElementinSize2NArray961 {
    public int repeatedNTimes(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int res = 0;
        for(int i = 0; i < nums.length; i++) {
            if(map.containsKey(nums[i])) {
                res = nums[i];
                break;
            }
            map.put(nums[i], map.getOrDefault(nums[i], 0)+ 1);
        }

        return res;
    }

}
