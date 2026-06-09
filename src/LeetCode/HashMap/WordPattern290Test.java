package LeetCode.HashMap;

import org.junit.Test;

import static org.junit.Assert.*;

public class WordPattern290Test {

    @Test
    public void wordPattern() {
        WordPattern290 wordPattern290 = new WordPattern290();
        assertEquals(true, wordPattern290.wordPattern("abba", "dog cat cat dog"));
    }
}