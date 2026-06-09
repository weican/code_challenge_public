package LeetCode.Overlap;

import java.util.Arrays;
import java.util.Comparator;

public class MeetingRoom252 {

    public boolean canAttendMeetings(Interval[] intervals) {
        /*
        Given an array of meeting time intervals consisting of start and end times [s1, e1], [s2, e2], ... ,
        determine if a person could attend all meetings.

        For example,
        Given [ [0, 30], [5, 10], [15, 20] ],
        return false.

        Ans:

        問題: 這題主要是需要檢查array 是否有overlap。

        可能要處理的的狀況 ex: [1,2],[1,4] or [3,4][2,5] or[2,4][3,5]

        Algorithm : 先排序好就可以由前到後比較value 的大小[1,2],[2,3],[4,5]。如果沒有先sort 則不好做比較。

        測試

        Follow up 衍生題型: 比較日期
        If a person can attend all meetings, there must NOT be any overlaps between any meetings.
        After sorting the intervals, we can compare the current end and next start.
         */

        Arrays.sort(intervals, new Comparator<Interval>() {
            @Override
            public int compare(Interval o1, Interval o2) {
                return o1.start - o2.start;
            }
        });


        for(int i = 0; i < intervals.length -1; i++) {
            if(intervals[i].end > intervals[i+1].start) {
                return false;
            }
        }



        return true;
    }
}
