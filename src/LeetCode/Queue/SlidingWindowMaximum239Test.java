package LeetCode.Queue;

import org.junit.Test;

import static org.junit.Assert.*;

public class SlidingWindowMaximum239Test {

    @Test
    public void maxSlidingWindow() {
        SlidingWindowMaximum239 slidingWindowMaximum239 = new SlidingWindowMaximum239();

        int[] ints = slidingWindowMaximum239.maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3);
    }
}