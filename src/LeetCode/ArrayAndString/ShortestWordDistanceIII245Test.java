package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class ShortestWordDistanceIII245Test {

    @Test
    public void shortestWordDistance() {
        ShortestWordDistanceIII245 shortestWordDistanceIII245 = new ShortestWordDistanceIII245();

//        assertEquals(3, shortestWordDistanceIII245.shortestWordDistance(
//                new String[] {"practice", "makes", "perfect", "coding", "makes"}, "makes", "makes"));

        assertEquals(1, shortestWordDistanceIII245.shortestWordDistance(
                new String[] {"practice", "makes", "perfect", "coding", "makes"}, "practice", "makes"));
    }
}