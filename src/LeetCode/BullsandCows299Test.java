package LeetCode;

import org.junit.Test;

import static org.junit.Assert.*;

public class BullsandCows299Test {

    @Test
    public void getHint() {
        BullsandCows299 bullsandCows299 = new BullsandCows299();

        assertEquals("1A3B", bullsandCows299.getHint("1807", "7810"));
    }
}