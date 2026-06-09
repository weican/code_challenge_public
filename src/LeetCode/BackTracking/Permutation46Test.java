package LeetCode.BackTracking;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class Permutation46Test {

    @Test
    public void permute() {
        Permutation46 permutation46 = new Permutation46();

        List<List<Integer>> res =  permutation46.permute(new int[] {1,2,3});
        System.out.println(res);
    }
}