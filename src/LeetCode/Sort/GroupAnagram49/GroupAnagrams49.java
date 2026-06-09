package LeetCode.Sort.GroupAnagram49;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;

public class GroupAnagrams49 {
    public String[] groupAnagrams(String[] strs) {

        /*
        有一個字串陣列，請排序並把重組字放到相鄰的位置
         input: "apple", "banana", "carrot", "ele", "duck", "papel", "tarroc", "cudk", "eel", "lee"
         output: [banana, carrot, tarroc, apple, papel, duck, cudk, ele, eel, lee]

         Ans:
            首先，我們先對每個字串的字母做排序，如果是Anagrams 會是相同的字母排序
            for example:
               ele => eel
               lee => eel
               eel => eel
            然後用comparator compareTo() 來做排序
         */

        Arrays.sort(strs, new AnagramComparator());

        return strs;
    }

    public String sortChars(String s) {
        char[] content = s.toCharArray();
        Arrays.sort(content);
        return new String(content);
    }

    public String[] groupAnargams2(String[] strs) {
        /*
        將重組字的單字放在同一組裡
        It is using hashMap with linkedlist to store same anargam

        hash map

        key   : value
        "eel" :  "ele" -> "eel"
        "cudk" : "cudk" -> "duck"


         */
        var hash = new HashMap<String, LinkedList<String>>();
        for(String str : strs) {
            String key = sortChars(str);
            if(!hash.containsKey(key)) {
                hash.put(key, new LinkedList<>());
            }
            // Access the linkedList by key and add new word
            var anagrams = hash.get(key);
            anagrams.push(str);
        }

        // Convert hash to array
        int index = 0;
        String[] res = new String[strs.length];
        for(String key : hash.keySet()) {
            var list = hash.get(key);
            for(String data : list) {
                res[index] = data;
                index++;
            }
        }
        return res;
    }

}


