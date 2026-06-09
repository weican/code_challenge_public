package LeetCode.SlidingWindow;

import org.junit.Test;

import static org.junit.Assert.*;

public class MinimumWindowSubstring76Test {

    @Test
    public void minWindow() {
        MinimumWindowSubstring76 minimumWindowSubstring76 = new MinimumWindowSubstring76();

        assertEquals("BANC", minimumWindowSubstring76.minWindow("ADOBECODEBANC", "ABC"));
    }

    @Test
    public void minWindow1() {
        MinimumWindowSubstring76 minimumWindowSubstring76 = new MinimumWindowSubstring76();

        assertEquals("BANC", minimumWindowSubstring76.minWindow1("ADOBECODEBANC", "ABC"));
    }
}