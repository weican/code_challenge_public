package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class MajorityElement169Test {

    @Test
    public void majorityElement() {
        MajorityElement169 majorityElement169 = new MajorityElement169();

        assertEquals(3, majorityElement169.majorityElement2(new int[] {3,2,3}));
//        assertEquals(2, majorityElement169.majorityElement(new int[] {2,2,1,1,1,2,2}));
    }
}