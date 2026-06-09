package LeetCode.BackTracking;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class Subsets78Test {
    Subsets78 subsets78;
    @Before
    public void init() {
        subsets78 = new Subsets78();
    }
    @Test
    public void subsets() {
        System.out.println(subsets78.subsets(new int[]{1, 2, 3}));
    }
    @Test
    public void subsets2() {
        System.out.println(subsets78.subsets2(new int[]{1, 2, 3}));
    }
}