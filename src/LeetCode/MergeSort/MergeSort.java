package LeetCode.MergeSort;

import java.util.Arrays;

public class MergeSort {

    public void mergeSort(int[] array, int low, int high) {

        if(low < high) {
            int mid = (high + low) / 2;
            mergeSort(array, low, mid);  //sort in left
            mergeSort(array, mid+1, high);  //sort in right
            merge(array, low, mid, high);  //merge the array
        }

//        System.out.println(Arrays.toString(array));

    }

    void  merge(int[] array, int low, int mid, int high) {
        int[] helper = new int[array.length];

        for(int i = low; i <= high; i++) {
            helper[i] = array[i];
        }

        int helperLeft = low;
        int helperRight = mid + 1;
        int current = low;

        /**
         * Iterator , 比較左邊與右邊，將小的value 放回去target array
         */
        while(helperLeft <= mid && helperRight <= high) {
            if(helper[helperLeft] <= helper[helperRight]) {
                array[current] = helper[helperLeft];
                helperLeft++;
            } else {
                //right's value is small than left
                array[current] = helper[helperRight];
                helperRight++;
            }
            current++;
        }
        //push remaining value to target array
        int remaining = mid - helperLeft;
        for(int i = 0; i <= remaining; i++) {
            array[current + i] = helper[helperLeft + i];
        }

    }

}
