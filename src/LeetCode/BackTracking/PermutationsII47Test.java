package LeetCode.BackTracking;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class PermutationsII47Test {

    @Test
    public void permuteUnique() {
        PermutationsII47 permutationsII47 = new PermutationsII47();

        List<List<Integer>> res =  permutationsII47.permuteUnique(new int[] {1,1,2});
        System.out.println(res);
    }

    @Test
    public void permuteUnique2() {
        PermutationsII47 permutationsII47 = new PermutationsII47();

        List<List<Integer>> res =  permutationsII47.permuteUnique1(new int[] {1,1,2});
        System.out.println(res);
    }
}