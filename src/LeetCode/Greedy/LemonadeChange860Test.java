package LeetCode.Greedy;

import org.junit.Test;

import static org.junit.Assert.*;

public class LemonadeChange860Test {

    @Test
    public void lemonadeChange() {
        LemonadeChange860  lemonadeChange860 = new LemonadeChange860();

        assertEquals(true, lemonadeChange860.lemonadeChange(new int[] {5,5,5,10,20}));
        assertEquals(false, lemonadeChange860.lemonadeChange(new int[] {10,20}));
        assertEquals(false, lemonadeChange860.lemonadeChange(new int[] {5,10,10,20}));
    }
}