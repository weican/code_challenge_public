package LeetCode.Sort.QuickSort;

public class QuickSort {

    public int[] run(int arr[]) {

        sort(arr, 0, arr.length - 1);

        return  arr;
    }

    void sort(int[] arr, int left, int right) {
        int index = partition(arr, left, right);

        if(left < right ) {
            if (left < index - 1) {
                sort(arr, left, index - 1);
            }
            if (index < right) {
                sort(arr, index, right);
            }
        }

    }

    int partition(int[] arr, int left, int right) {
        int pivot = arr[(left + right) / 2];

        while( left <= right) {
            while( arr[left] < pivot)
                left++;

            while(arr[right] > pivot)
                right--;

            if(left <= right) {
                int tmp = arr[left];
                arr[left] = arr[right];
                arr[right] = tmp;
                left++;
                right--;
            }
        }

        return left;
    }


}
