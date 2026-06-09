package LeetCode.Overlap;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class MeetingRoomIITest {


    MeetingRoomII meetingRoomII = new MeetingRoomII();

    @Test
    public void run() {
//        System.out.println(meetingRoomII.run(intervals));
        Interval[] intervals = new Interval[]
                {   new Interval(2,15),new Interval(36,45), new Interval(10,11),
                        new Interval(9,29),new Interval(16,23), new Interval(4,9),
                        new Interval(45,46)};
        Assert.assertEquals(3, meetingRoomII.run(intervals));
    }

    @Test
    public void run2() {
        Interval[] intervals = new Interval[]
                { new Interval(2,15),new Interval(1,5), new Interval(4,5)};
        Assert.assertEquals(3, meetingRoomII.run(intervals));
    }

    @Test
    public void run3() {
        Interval[] intervals = new Interval[]
                { new Interval(1,3),new Interval(3,5), new Interval(5,6), new Interval(2,4)};
        Assert.assertEquals(2, meetingRoomII.run(intervals));
    }

}