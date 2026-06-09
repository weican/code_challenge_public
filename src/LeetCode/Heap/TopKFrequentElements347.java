package LeetCode.Heap;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.*;
import java.util.stream.Collectors;

public class TopKFrequentElements347 {
    /*
    Given a non-empty array of integers, return the k most frequent elements.

Example 1:

Input: nums = [1,1,1,2,2,3], k = 2
Output: [1,2]
Example 2:

Input: nums = [1], k = 1
Output: [1]
Note:

You may assume k is always valid, 1 ≤ k ≤ number of unique elements.
Your algorithm's time complexity must be better than O(n log n), where n is the array's size.


     */

    public List<Integer> topKFrequent(int[] elements, int n) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int i = 0; i < elements.length; i++) {
            if(map.containsKey(elements[i])) {
                Integer tmp = map.get(elements[i]);
                map.put(elements[i], ++tmp);
            } else {
                map.put(elements[i], 1);
            }
        }
        List<Map.Entry<Integer,Integer>> list = map.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .collect(Collectors.toList())
                .subList(map.entrySet().size() - n, map.entrySet().size());

        List<Integer> res = new ArrayList<>();
        for(Object o : list) {
            Map.Entry tmp2 = (Map.Entry) o;
            res.add((int)tmp2.getKey());
        }
        return res;

    }

    public List<Integer> topKFrequent2(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();

        for(int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>(Comparator.comparingInt(count::get));

        for(int n: count.keySet()) {
            heap.add(n);
            if(heap.size() > k) {
                heap.poll();
            }
        }

        List<Integer> top_k = new LinkedList<>();
        while (!heap.isEmpty()) {
            top_k.add(heap.poll());

        }
        Collections.reverse(top_k);

        return top_k;

    }


    public int[] topKFrequent3(int[] nums, int k) {
        // nums 中的元素 -> 该元素出现的频率
        Map<Integer, Integer> map = new HashMap<>();
        for(Integer num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        Queue<Map.Entry<Integer, Integer>> queue = new PriorityQueue<>((e1, e2) -> {
            // 队列按照键值对中的值（元素出现频率）从小到大排序
            return e1.getValue().compareTo(e2.getValue());
        });

        for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
            queue.offer(entry);
            if(queue.size() > k) {
                // 弹出最小元素，维护队列内是 k 个频率最大的元素
                queue.poll();
            }
        }

        int[] res = new int[k];
        for(int i = k -1; i>=0; i--) {
            // res 数组中存储前 k 个最大元素
            res[i] = queue.poll().getKey();
        }

        return res;
    }
}
