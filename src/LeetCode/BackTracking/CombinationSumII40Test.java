package LeetCode.BackTracking;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class CombinationSumII40Test {

    @Test
    public void combinationSum2() {
        CombinationSumII40 combinationSumII40 = new CombinationSumII40();
        List<List<Integer>> list = combinationSumII40.combinationSum2(new int[] {10,1,2,7,6,1,5}, 8);
        int[][] arr = list.stream()
                .map(l -> l.stream().mapToInt(Integer::intValue).toArray())
                .toArray(int[][]::new);
        assertArrayEquals(new int[] {1,1,6}, arr[0]);
        assertArrayEquals(new int[] {1,2,5}, arr[1]);
        System.out.println(combinationSumII40.combinationSum2(new int[] {10,1,2,7,6,1,5}, 8));
    }
}