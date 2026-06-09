package LeetCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ShuffleTheArray {
    public int[] shuffle(int[] nums, int n) {
        List<Integer> arr = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            arr.add(nums[i]);
            arr.add(nums[i+n]);
        }


        int i = 0;
        for (Integer val: arr) {
            nums[i++] = val;
        }

        return nums;
    }

    public int[] getStrongest(int[] arr, int k) {

        Arrays.sort(arr);

        int m = arr[(arr.length -1) /2 ];

        int[] res = new int[k];
        int left = 0;
        int right = arr.length - 1;

        for(int i = 0; i < k; i++) {

            System.out.println("arr[right] - m: " + Math.abs(arr[right] - m) + ",   arr[left] - m: "  + Math.abs(arr[left] - m));
            if(Math.abs(arr[right] - m) >= Math.abs(arr[left] - m)) {
                res[i] = arr[right];
                right--;
            } else {
                res[i] = arr[left];
                left++;
            }

        }


        return res;



    }

}
