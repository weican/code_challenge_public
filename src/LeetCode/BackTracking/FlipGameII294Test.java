package LeetCode.BackTracking;

import org.junit.Test;

import static org.junit.Assert.*;

public class FlipGameII294Test {

    @Test
    public void canWin() {
        FlipGameII294 flipGameII294 = new FlipGameII294();

        assertEquals(true, flipGameII294.canWin("++++"));
    }
}