package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class RansomNote383Test {

    @Test
    public void canConstruct() {
        RansomNote383 ransomNote383 = new RansomNote383();

       assertEquals(true, ransomNote383.canConstruct("aa", "aab"));
    }
}