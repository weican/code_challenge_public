package LeetCode.Greedy;

import java.util.Arrays;
import java.util.Comparator;

public class NonOverlappingIntervals435 {
    public int eraseOverlapIntervals(int[][] intervals) {

        /*
        1) sort by end, smaller end in front
        2) if end is same, sort by start, bigger start in front
        Total complexity: O(nlogn)

        这道题给了我们一堆区间，让求需要至少移除多少个区间才能使剩下的区间没有重叠，那么首先要给区间排序，根据每个区间的 start 来做升序排序，
        然后开始要查找重叠区间，判断方法是看如果前一个区间的 end 大于后一个区间的 start，那么一定是重复区间。
         */

        if(intervals == null || intervals.length == 0) return 0;
        Arrays.sort(intervals, (a,b) -> a[1] - b[1]);

        int count = 1;
        int end = intervals[0][1];  //first end
        for (int i = 1; i < intervals.length; i++) {
            if(intervals[i][0] >= end) { // current end greater than last end
                end = intervals[i][1];   // renew the end pointer
                count++;
            }
        }

        return intervals.length - count;

    }

}
