package LeetCode.Stack;

import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class NextGreaterElementI496Test {

    @Test
    public void nextGreaterElement() {
        NextGreaterElementI496 nextGreaterElementI496 = new NextGreaterElementI496();
        int[] res = nextGreaterElementI496.nextGreaterElement(new int[] {4,1,2}, new int[] {1,3,4,2});
        System.out.println(Arrays.toString(res));
    }
}