package LeetCode.HashMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class UncommonWordsfromTwoSentences884 {
    public String[] uncommonFromSentences(String s1, String s2) {
        Map<String, Integer> map = new TreeMap<>();
        String[] arr1 = s1.split(" ");
        String[] arr2 = s2.split(" ");

        for(String s : arr1) {
            int v = map.getOrDefault(s, 0);
            map.put(s, v+1);
        }
        for(String s : arr2) {
            int v = map.getOrDefault(s, 0);
            map.put(s, v+1);
        }

        ArrayList<String> list = new ArrayList<>();

        map.entrySet().forEach(x -> {
            if(x.getValue() ==1) {
                list.add(x.getKey());
            }
        });

        return list.toArray(new String[0]);
    }
}
