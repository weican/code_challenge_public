package LeetCode.Overlap;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class MergeIntervals56 {
    /*
    56. Merge Intervals
Medium

3437

255

Add to List

Share
Given a collection of intervals, merge all overlapping intervals.

Example 1:

Input: [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
Explanation: Since intervals [1,3] and [2,6] overlaps, merge them into [1,6].
Example 2:

Input: [[1,4],[4,5]]
Output: [[1,5]]
Explanation: Intervals [1,4] and [4,5] are considered overlapping.
NOTE: input types have been changed on April 15, 2019. Please reset to default code definition to get new method signature.
     */
    /*
    这道和之前那道 Insert Interval 很类似，这次题目要求我们合并区间，之前那题明确了输入区间集是有序的，而这题没有，
    所以我们首先要做的就是给区间集排序，由于我们要排序的是个结构体，所以我们要定义自己的 comparator，才能用 sort 来排序，
    我们以 start 的值从小到大来排序，排完序我们就可以开始合并了，首先把第一个区间存入结果中，然后从第二个开始遍历区间集，
    如果结果中最后一个区间和遍历的当前区间无重叠，直接将当前区间存入结果中，如果有重叠，
    将结果中最后一个区间的 end 值更新为结果中最后一个区间的 end 和当前 end 值之中的较大值，然后继续遍历区间集，
    以此类推可以得到最终结果，代码如下：
     */
    public int[][] merge(int[][] intervals) {

        if(intervals.length <= 1) {
            return intervals;
        }
        // Sort by ascending starting point
        Arrays.sort(intervals, (i1,i2) -> Integer.compare(i1[0],i2[0]));

        List<int[]> result = new ArrayList<>();
        int[] newInterval = intervals[0];  // previous interval data
        result.add(newInterval);

        for(int[] interval : intervals) {
            if(interval[0] <= newInterval[1]) { // Overlapping intervals, move the end if needed
                newInterval[1] = Math.max(newInterval[1], interval[1]);
            } else {  // Disjoint intervals, add the new interval to the list
                newInterval = interval;
                result.add(newInterval);
            }
        }

        return result.toArray(new int[result.size()][]);

    }


    public int[][] merge1(int[][] intervals) {
        LinkedList<int[]> res = new LinkedList<>();

        Arrays.sort(intervals, (a,b) -> {
            return a[0] - b[0];
        });

        res.add(intervals[0]);
        for(int i = 1; i < intervals.length; i++) {
            int[] current = intervals[i];
            // res 中最后一个元素的引用 reference
            int[] last = res.getLast();
            if(current[0] <= last[1]) {
                last[1] = Math.max(current[1], last[1]);
            } else {
                // 处理下一个待合并区间
                res.add(current);
            }
        }

        return res.toArray(new int[0][0]);
    }
}
