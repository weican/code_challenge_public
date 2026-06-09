package LeetCode.Sort.GroupAnagram49;

import org.junit.Test;

import java.util.Arrays;

public class GroupAnagrams49Test {

    @Test
    public void groupAnagrams() {
        GroupAnagrams49 groupAnagrams = new GroupAnagrams49();
        String[] array = {"apple", "banana", "carrot", "ele", "duck", "papel", "tarroc", "cudk", "eel", "lee"};

        System.out.println(Arrays.toString(groupAnagrams.groupAnagrams(array)));

        System.out.println(Arrays.toString(groupAnagrams.groupAnargams2(array)));

    }
}