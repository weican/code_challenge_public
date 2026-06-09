package LeetCode.BackTracking;

import org.junit.Test;

import static org.junit.Assert.*;

public class Combinations77Test {

    @Test
    public void combine() {
        Combinations77 combinations77 = new Combinations77();

        System.out.println(combinations77.combine(4, 2));
        System.out.println(combinations77.combine(1, 1));
    }

    @Test
    public void combine2() {
        Combinations77 combinations77 = new Combinations77();

        System.out.println(combinations77.combine2(4, 2));
        System.out.println(combinations77.combine2(1, 1));
    }
}