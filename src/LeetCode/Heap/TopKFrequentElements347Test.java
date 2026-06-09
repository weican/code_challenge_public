package LeetCode.Heap;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class TopKFrequentElements347Test {

    TopKFrequentElements347 topKFrequentElements347 = new TopKFrequentElements347();
    @Test
    public void topKFrequent() {

        List<Integer> res = topKFrequentElements347.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2);
        int[] arr = res.stream().mapToInt(Integer::intValue).toArray();
        assertArrayEquals(new int[]{2,1},arr);
    }

    @Test
    public void topKFrequent2() {

        List<Integer> res = topKFrequentElements347.topKFrequent2(new int[]{1, 1, 1, 2, 2, 3}, 2);
        int[] arr = res.stream().mapToInt(Integer::intValue).toArray();
        assertArrayEquals(new int[]{1,2},arr);
    }
}