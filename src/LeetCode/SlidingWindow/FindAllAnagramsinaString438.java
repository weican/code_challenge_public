package LeetCode.SlidingWindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class FindAllAnagramsinaString438 {

    public List<Integer> findAnagrams(String s, String p) {

        HashMap<Character, Integer> windowMap = new HashMap<>();
        HashMap<Character, Integer> pMap = new HashMap<>();

        for(int i = 0; i < p.length(); i++) {
            char c = p.charAt(i);
            pMap.put(c, pMap.getOrDefault(c, 0) + 1);
        }
        int left = 0, right = 0, count = 0;
        ArrayList<Integer> res = new ArrayList<>();
        // ================== 模板：开始滑动窗口=====================
        while(right < s.length()) {
            // =========== 模板：向右滑动窗口，装填满足的字符到map中==========
            char c = s.charAt(right);
            right++;
            if(pMap.containsKey(c)) {
                windowMap.put(c, windowMap.getOrDefault(c, 0) + 1);
                if(windowMap.get(c).equals(pMap.get(c))) {
                    count++;
                }
            }
            // =========== 根据题意：此时“有可能”出现满足条件的解 ==========
            while(right - left == p.length()) {
                // ============= 根据题意：获取“真正”满足条件的解 =============
                if(count == pMap.size()) {
                    res.add(left);
                }

                // ========== 模板：左指针向右滑动，寻找下一个可行解/优化已知解======
                char d = s.charAt(left);
                left++;
                if(pMap.containsKey(d)) {
                    if(windowMap.get(d).equals(pMap.get(d))){
                        count--;
                    }
                    windowMap.put(d, windowMap.getOrDefault(d, 0 ) - 1);
                }
            }
        }

        return res;
    }
}
