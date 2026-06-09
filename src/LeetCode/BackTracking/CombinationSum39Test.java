package LeetCode.BackTracking;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class CombinationSum39Test {

    @Test
    public void combinationSum() {
        CombinationSum39 combinationsum39 = new CombinationSum39();

        System.out.println(combinationsum39.combinationSum(new int[]{2, 3, 5}, 8));
    }

    @Test
    public void combinationSum1() {
        CombinationSum39 combinationsum39 = new CombinationSum39();
        List<List<Integer>> list =  combinationsum39.combinationSum1(new int[]{2,3,5}, 8);
        int[][] arr = list.stream()
                .map(l -> l.stream().mapToInt(Integer::intValue).toArray())
                .toArray(int[][]::new);
        assertArrayEquals(new int[] {2,2,2,2}, arr[0]);
        System.out.println(combinationsum39.combinationSum1(new int[]{2, 3, 5}, 8));
    }
}