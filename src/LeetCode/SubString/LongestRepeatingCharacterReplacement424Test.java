package LeetCode.SubString;

import org.junit.Test;

import static org.junit.Assert.*;

public class LongestRepeatingCharacterReplacement424Test {

    @Test
    public void characterReplacement() {
        LongestRepeatingCharacterReplacement424 longestRepeatingCharacterReplacement424 =
                new LongestRepeatingCharacterReplacement424();

//        assertEquals(4, longestRepeatingCharacterReplacement424.characterReplacement("ABAB",2));
        assertEquals(4, longestRepeatingCharacterReplacement424.characterReplacement("AABABBA",1));
    }
}