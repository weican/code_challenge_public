package LeetCode.SubString;

import org.junit.Test;

import static org.junit.Assert.*;

public class PermutationInString567Test {

    @Test
    public void checkInclusion() {
        PermutationInString567 permutationInString567 = new PermutationInString567();

        assertEquals(true, permutationInString567.checkInclusion("ab", "eidbaooo"));
        assertEquals(true, permutationInString567.checkInclusion2("ab", "eidbaooo"));
    }
}