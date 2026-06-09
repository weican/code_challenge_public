package LeetCode.Heap;

import java.util.PriorityQueue;

public class KthLargestElementInAStream703 {

    /*
    Design a class to find the kth largest element in a stream. Note that it is the kth largest element in the sorted order,
    not the kth distinct element.

Your KthLargest class will have a constructor which accepts an integer k and an integer array nums, which contains initial
elements from the stream. For each call to the method KthLargest.add, return the element representing the kth largest element
in the stream.

Example:

int k = 3;
int[] arr = [4,5,8,2];
KthLargest kthLargest = new KthLargest(3, arr);
kthLargest.add(3);   // returns 4
kthLargest.add(5);   // returns 5
kthLargest.add(10);  // returns 5
kthLargest.add(9);   // returns 8
kthLargest.add(4);   // returns 8
Note:
You may assume that nums' length ≥ k-1 and k ≥ 1.


這題問的是，要求如何做動態的k 大的值

所以我們使用priority queue 的最小堆。並不要存k th 的數字，因為用不到了。
     */

    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    int k = 0;

    public KthLargestElementInAStream703(int k, int[] nums) {

        for (int num : nums) {
            minHeap.offer(num);
        }

        this.k = k;
    }

    public int add(int val) {

        minHeap.offer(val);

        while(minHeap.size() > k) {
            minHeap.poll();
        }

        return minHeap.peek();

    }
}
