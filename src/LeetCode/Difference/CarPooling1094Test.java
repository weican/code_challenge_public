package LeetCode.Difference;

import org.junit.Test;

import static org.junit.Assert.*;

public class CarPooling1094Test {

    @Test
    public void carPooling() {
        CarPooling1094 carPooling1094 = new CarPooling1094();

        boolean carPooling = carPooling1094.carPooling(new int[][]{{2, 1, 5}, {3, 3, 7}}, 4);
        assertFalse(carPooling);
    }
}