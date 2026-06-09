package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class ShortestWordDistance243Test {

    @Test
    public void shortestDistance() {
        ShortestWordDistance243 shortestWordDistance243 = new ShortestWordDistance243();
        assertEquals(3, shortestWordDistance243.shortestDistance(
                new String[] {"practice", "makes", "perfect", "coding", "makes"}, "coding", "practice" ));
    }
}