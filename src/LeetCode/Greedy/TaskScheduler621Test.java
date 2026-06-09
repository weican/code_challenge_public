package LeetCode.Greedy;

import org.junit.Test;

import static org.junit.Assert.*;

public class TaskScheduler621Test {

    @Test
    public void leastInterval() {
        TaskScheduler621 taskScheduler621 = new TaskScheduler621();

//        assertEquals(8, taskScheduler621.leastInterval(new char[] {'A','A','A','B','B','B'}, 2));
        assertEquals(8, taskScheduler621.leastInterval2(new char[] {'A','A','A','B','B','B'}, 2));
    }
}