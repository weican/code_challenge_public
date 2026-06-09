package LeetCode.SlidingWindow;

import org.junit.Test;

import static org.junit.Assert.*;

public class Vowels1456Test {

    @Test
    public void maxVowels() {

        Vowels1456 vowels1456 = new Vowels1456();
        assertEquals(3, vowels1456.maxVowels("abciiidef", 3));
        assertEquals(4, vowels1456.maxVowels("weallloveyou", 7));
        assertEquals(2, vowels1456.maxVowels("aeiou", 2));
    }
}