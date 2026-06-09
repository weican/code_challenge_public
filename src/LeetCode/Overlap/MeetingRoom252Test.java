package LeetCode.Overlap;

import org.junit.Assert;
import org.junit.Test;

public class MeetingRoom252Test {

    @Test
    public void canNotAttendMeetings() {
        Interval[] intervals = new Interval[4];
        intervals[0] = new Interval(5,6);
        intervals[1] = new Interval(1,2);
        intervals[2] = new Interval(3,4);
        intervals[3] = new Interval(3,5);

        MeetingRoom252 meetingRoom = new MeetingRoom252();
        boolean tmp = meetingRoom.canAttendMeetings(intervals);
        Assert.assertFalse(tmp);
        System.out.println(tmp? "OK": "Overlap");
    }

    @Test
    public void canAttendMeetings() {
        Interval[] intervals = new Interval[4];
        intervals[0] = new Interval(5,6);
        intervals[1] = new Interval(1,2);
        intervals[2] = new Interval(3,4);
        intervals[3] = new Interval(6,7);

        MeetingRoom252 meetingRoom = new MeetingRoom252();
        boolean tmp = meetingRoom.canAttendMeetings(intervals);
        Assert.assertTrue(tmp);
        System.out.println(tmp? "OK": "Overlap");
    }
}