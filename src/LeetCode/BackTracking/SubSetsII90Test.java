package LeetCode.BackTracking;

import org.junit.Test;

import static org.junit.Assert.*;

public class SubSetsII90Test {

    @Test
    public void subsetsWithDup() {
        SubSetsII90 subSetsII90 = new SubSetsII90();

//        System.out.println(subSetsII90.subsetsWithDup(new int[]{1, 2, 2}));
        System.out.println(subSetsII90.subsetsWithDup(new int[]{2,2,2}));
    }

    @Test
    public void subsetsWithDup1() {
        SubSetsII90 subSetsII90 = new SubSetsII90();

//        System.out.println(subSetsII90.subsetsWithDup(new int[]{1, 2, 2}));
        System.out.println(subSetsII90.subsetsWithDup1(new int[]{2,2,2}));
    }
}