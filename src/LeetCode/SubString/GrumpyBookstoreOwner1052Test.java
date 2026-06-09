package LeetCode.SubString;

import org.junit.Test;

import static org.junit.Assert.*;

public class GrumpyBookstoreOwner1052Test {

    GrumpyBookstoreOwner1052 grumpyBookstoreOwner1052 = new GrumpyBookstoreOwner1052();

    @Test
    public void maxSatisfied() {

        assertEquals(16, grumpyBookstoreOwner1052.maxSatisfied(new int[] {1,0,1,2,1,1,7,5}, new int[] {0,1,0,1,0,1,0,1},3));
    }
    @Test
    public void maxSatisfied2() {
        assertEquals(16, grumpyBookstoreOwner1052.maxSatisfied2(new int[] {1,0,1,2,1,1,7,5}, new int[] {0,1,0,1,0,1,0,1},3));
    }
}