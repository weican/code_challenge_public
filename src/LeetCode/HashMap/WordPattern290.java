package LeetCode.HashMap;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class WordPattern290 {
    /*
    Given a pattern and a string str, find if str follows the same pattern.

Here follow means a full match, such that there is a bijection between a letter in pattern and a non-empty word in str.

Example 1:

Input: pattern = "abba", str = "dog cat cat dog"
Output: true
Example 2:

Input:pattern = "abba", str = "dog cat cat fish"
Output: false
Example 3:

Input: pattern = "aaaa", str = "dog cat cat dog"
Output: false
Example 4:

Input: pattern = "abba", str = "dog dog dog dog"
Output: false
Notes:
You may assume pattern contains only lowercase letters, and str contains lowercase letters that may be separated by a single space.
     */
    /*
    这道题给我们一个模式字符串，又给我们一个单词字符串，让我们求单词字符串中单词出现的规律是否符合模式字符串中的规律。
    那么首先想到就是用 HashMap 来做，建立模式字符串中每个字符和单词字符串每个单词之间的映射，而且这种映射必须是一对一关系的，不能 'a' 和 'b'
    同时对应 'dog'，也不能 'a' 同时对应到 'dog' 和 'cat'，所以我们在碰到一个新字符时，首先检查其是否在 HashMap 中出现，若出现，
    其映射的单词若不是此时对应的单词，则返回 false。如果没有在 HashMap 中出现，我们还要遍历一遍 HashMap，看新遇到的单词是否已经是其中的映射，
    若已经有其他映射，直接返回 false，如果没有，再跟新遇到的字符建立映射。最后循环退出后，
    要检查此时的 i 是否和 n 相同，这是检查一对一映射的最后一步，因为当 str 中的单词处理完了之后，pattern 中就不能有多余的字符了，参见代码如下：
     */
    public boolean wordPattern(String pattern, String str) {
        String[] words = str.split(" ");
        if(words.length != pattern.length())
            return false;


        Map<Character, String> dict = new HashMap<>();
        Set<String> set = new HashSet<>();

        for(int i = 0; i < words.length; i++) {
            char c = pattern.charAt(i);
            if(!dict.containsKey(c)) {
                if(!set.add(words[i])) {
                    return false;
                }
                dict.put(c, words[i]);
            } else if(!dict.get(c).equals(words[i])) {
                return false;
            }
        }
        return true;
    }
}
