package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class MissingNumber268Test {

    MissingNumber268 missingNumber268 = new MissingNumber268();

    @Test
    public void missingNumber() {


        assertEquals(2, missingNumber268.missingNumber(new int[]{3, 0, 1}));

        assertEquals(2, missingNumber268.missingNumber2(new int[]{3, 0, 1}));
    }
}