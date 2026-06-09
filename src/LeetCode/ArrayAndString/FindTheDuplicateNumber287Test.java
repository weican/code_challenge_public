package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class FindTheDuplicateNumber287Test {

    @Test
    public void findDuplicate() {
        FindTheDuplicateNumber287 findTheDuplicateNumber287 = new FindTheDuplicateNumber287();

        assertEquals(2, findTheDuplicateNumber287.findDuplicate(new int[]{1,3,4,2,2}));
        assertEquals(2, findTheDuplicateNumber287.findDuplicate2(new int[]{1,3,4,2,2}));
//        assertEquals(2, findTheDuplicateNumber287.findDuplicate3(new int[]{1,3,4,2,2}));
        assertEquals(9, findTheDuplicateNumber287.findDuplicate3(new int[]{2,5,9,6,9,3,8,9,7,1}));

    }
}