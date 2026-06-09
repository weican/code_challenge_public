package LeetCode.DP;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class Triangle120Test {

    @Test
    public void minimumTotal() {

        Triangle120 triangle120 =  new Triangle120();

        List<List<Integer>> triangle = new ArrayList<>();
        triangle.add(Arrays.asList(2));
        triangle.add(Arrays.asList(3,4));
        triangle.add(Arrays.asList(6,5,7));
        triangle.add(Arrays.asList(4,1,8,3));

        assertEquals(11, triangle120.minimumTotal(triangle));
    }
}