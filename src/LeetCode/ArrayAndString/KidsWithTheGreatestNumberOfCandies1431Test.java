package LeetCode.ArrayAndString;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class KidsWithTheGreatestNumberOfCandies1431Test {

    @Test
    public void kidsWithCandies() {
        KidsWithTheGreatestNumberOfCandies1431 kid = new KidsWithTheGreatestNumberOfCandies1431();

        List<Boolean> res = kid.kidsWithCandies(new int[] {2,3,5,1,3}, 3);

        Boolean[] tmp = new Boolean[res.size()];
        tmp = res.toArray(tmp);
        assertArrayEquals(new Boolean[] {true,true,true,false,true}, tmp);
    }
}