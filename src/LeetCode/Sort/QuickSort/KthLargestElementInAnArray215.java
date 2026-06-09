package LeetCode.Sort.QuickSort;

import java.util.*;

public class KthLargestElementInAnArray215 {
    /*
    Find the kth largest element in an unsorted array.
    Note that it is the kth largest element in the sorted order,
    not the kth distinct element.
    請注意，它是排序順序中的第k個最大元素，
     不是第k個不同的元素。
Example 1:

Input: [3,2,1,5,6,4] and k = 2
Output: 5
Example 2:

Input: [3,2,3,1,2,4,5,5,6] and k = 4
Output: 4
Note:
You may assume k is always valid, 1 ≤ k ≤ array's length.
     */

    public int findKthLargest(int[] nums, int k) {
        if (nums == null || nums.length < 0) return -1;
        int len = nums.length;
        int left = 0;
        int right = len - 1;
        Random random = new Random();

        while (left <= right) {

            int choosePivotIndex = random.nextInt(right - left + 1) + left;

            int finalIndexOfChoosePivot = partition(nums, left, right, choosePivotIndex);

            if (finalIndexOfChoosePivot == len - k)
                return nums[finalIndexOfChoosePivot];
            else if (finalIndexOfChoosePivot > len - k) {
                right = finalIndexOfChoosePivot - 1;
            } else {
                left = finalIndexOfChoosePivot + 1;
            }

        }
        return -1;
    }

    private int partition(int[] nums, int left, int right, int pivotIndex) {
        // Grab the value at the pivot index we passed in
        int pivotValue = nums[pivotIndex];
        /*
            Remember how partitioning works? We need to keep track of where
            we last placed an item in the section of items "less than the
            pivot"

            We keep track of the tail index of this section. We will
            need this later
        */
        int lesserItemIndex = left;
        /*
        Move the item at the 'pivotIndex' OUT OF THE WAY. We are about to
        bulldoze through the partitioning space and we don't want it in
        the way
        */
        System.out.println(Arrays.toString(nums) + ", pivotIndex:" + pivotIndex + ", right:" + right );
        swap(nums, pivotIndex, right);
        System.out.println(Arrays.toString(nums));
          /*
            Iterate from the left bound to 1 index right before the right bound
            (where the choosen pivot value is now sitting in saftey)
          */
        for (int i = left; i < right; i++) {
             /*
              If this item is less than the 'pivotValue' then we need to move
              this item to the section of items "less than the pivot"
              'lesserItemsTailIndex' keeps track of where we need to swap into
              next...after doing the swap we advance it...you see how this is
              coming together?
            */
            if (nums[i] < pivotValue) {
                System.out.println(Arrays.toString(nums));
                swap(nums, i, lesserItemIndex);
                System.out.println(Arrays.toString(nums));
                lesserItemIndex++;
            }
        }

      /*
        Ok...partitioning is done. Swap the pivot item BACK into the space we just
        partitioned at the 'lesserItemsTailIndex'...that's where the pivot item
        belongs
        In the middle of the "sandwich".
      */
        System.out.println(Arrays.toString(nums) + ", pivotIndex:" + pivotIndex + ", right:" + pivotIndex );
        swap(nums, right, lesserItemIndex);
        System.out.println(Arrays.toString(nums));
      /*
        Return the index of where we just put the pivot so that the caller knows its
        final resting place (so that the caller can make the decisions it needs)
      */
        return lesserItemIndex;

    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i];
        nums[i] = nums[j];
        nums[j] = tmp;
    }

    public int findKthLargest2(int[] nums, int k) {
        if (nums == null || nums.length < k) return 0;
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));

        return nums[nums.length - k];
    }

    /*
    二叉堆的解法比较简单，实际写算法题的时候，推荐大家写这种解法。

可以把小顶堆 pq 理解成一个筛子，较大的元素会沉淀下去，较小的元素会浮上来；当堆大小超过 k 的时候，我们就删掉堆顶的元素，因为这些元素比较小，而我们想要的是前 k 个最大元素嘛。

当 nums 中的所有元素都过了一遍之后，筛子里面留下的就是最大的 k 个元素，而堆顶元素是堆中最小的元素，也就是「第 k 个最大的元素」。

二叉堆插入和删除的时间复杂度和堆中的元素个数有关，在这里我们堆的大小不会超过 k，所以插入和删除元素的复杂度是 O(logK)，再套一层 for 循环，总的时间复杂度就是 O(NlogK)。

当然，这道题可以有效率更高的解法叫「快速选择算法」，只需要 O(N) 的时间复杂度。

快速选择算法不用借助二叉堆结构，而是稍微改造了快速排序的算法思路，有兴趣的读者可以看详细题解。
     */
    public int findKthLargest3(int[] nums, int k) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for( int m : nums){
            pq.offer(m);
            if(pq.size() > k) {
                pq.poll();
            }
        }

        return pq.peek();

    }
}
