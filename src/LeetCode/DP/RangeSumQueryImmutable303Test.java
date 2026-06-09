package LeetCode.DP;

import LeetCode.ArrayAndString.RansomNote383;
import org.junit.Test;

import static org.junit.Assert.*;

public class RangeSumQueryImmutable303Test {

    @Test
    public void sumRange() {
        RangeSumQueryImmutable303 rangeSumQueryImmutable303 = new RangeSumQueryImmutable303(new int[] {-2, 0, 3, -5, 2, -1});
        assertEquals(1, rangeSumQueryImmutable303.sumRange(0,2));
        assertEquals(1, rangeSumQueryImmutable303.sumRange2(0,2));
    }
}