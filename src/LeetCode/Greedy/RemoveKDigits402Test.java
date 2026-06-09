package LeetCode.Greedy;

import org.junit.Test;

import static org.junit.Assert.*;

public class RemoveKDigits402Test {

    @Test
    public void removeKdigits() {
        RemoveKDigits402 removeKDigits402 = new RemoveKDigits402();

        assertEquals("1219", removeKDigits402.removeKdigits("1432219", 3));
        assertEquals("200", removeKDigits402.removeKdigits("10200", 1));

    }
}