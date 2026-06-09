package LeetCode.Difference;

import org.junit.Test;

import static org.junit.Assert.*;

public class CorporateFlightBookings1109Test {

    @Test
    public void corpFlightBookings() {
        CorporateFlightBookings1109 corporateFlightBookings1109 = new CorporateFlightBookings1109();

        int[] ints = corporateFlightBookings1109.corpFlightBookings(new int[][]{{1, 2, 10}, {2, 3, 20}, {2, 5, 25}}, 5);

        assertArrayEquals(new int[] {10,55,45,25,25}, ints);
    }
}