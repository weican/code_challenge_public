package LeetCode.Overlap;

import java.util.*;

public class MeetingRoomII {

    /*
    Given an array of meeting time intervals consisting of start and end times [[s1,e1],[s2,e2],...] (si < ei),
    find the minimum number of conference rooms required.


    Solution:
    The basic idea of the solution is that we sequentially assign meeting to a room.
    We use a min heap to track the earliest ending meeting. Whenever an old meeting ends before a new meeting starts,
    we remove the old meeting. Otherwise, we need an extra room.

     2_____________15
       4______9
              9___________________29
                    16________23
                                     36________45

      Step
      count 1,  queue -> 15
      count 2,  queue -> 9,15  if start is less thn end which is not enough space for meeting.
      count 2,  queue -> 15   if start is greater equal than end value, pop the smallest value from queue
                              (代表開始時間晚於結束時間，也就是說，有空房間了)
      count 2,  queue -> 15,29
      count 2,  queue -> 23,29
      count 2,  queue -> 29,36

        More solutions
        https://www.cnblogs.com/grandyang/p/5244720.html

     */
    public int run(Interval[] intervals) {
        if(intervals.length == 0) return 0;

        Arrays.sort(intervals, Comparator.comparingInt(o -> o.start));
//        for (Interval interval : intervals) {
//            System.out.println(interval.start + "," + interval.end);
//        }

        var queue = new PriorityQueue<Integer>();

        for(Interval interval : intervals) {

            if(queue.isEmpty()) {
                queue.offer(interval.end);
            } else {
                if(interval.start >= queue.peek())   // Check if there is any meeting which has finished at the time
                    queue.poll();

                queue.offer(interval.end);
            }
        }
        System.out.println(queue);
        return queue.size();


    }
}
