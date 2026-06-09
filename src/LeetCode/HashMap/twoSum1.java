package LeetCode.HashMap;

import java.util.HashMap;

public class twoSum1 {
    public int[] twoSum(int[] nums, int target) {

        //[2, 7, 11, 15] traget =22
        //hashMap: {2,0}, {7,1},{11,3},{15,4}
        //2 + 7 = 9
        //2 + 11 = 13
        // 2 + 15 = 17
        // 22 - 7 = 15
        // {4,1}
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            if(map.containsKey(target - nums[i]))
                return new int[] {i, map.get(target - nums[i])};
            map.put(nums[i],i);
        }

        return new int[]  {-1,-1};
    }
}
