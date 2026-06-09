package LeetCode;

import org.junit.Test;

import static org.junit.Assert.*;

public class ShuffleTheArrayTest {

    @Test
    public void getStrongest() {

        ShuffleTheArray shuffleTheArray = new ShuffleTheArray();

        assertArrayEquals(new int[] {5,1},
                shuffleTheArray.getStrongest(new int[] {1,2,3,4,5}, 2));

    }
}