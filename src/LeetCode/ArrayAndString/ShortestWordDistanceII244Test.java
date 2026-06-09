package LeetCode.ArrayAndString;

import org.junit.Test;

import static org.junit.Assert.*;

public class ShortestWordDistanceII244Test {

    @Test
    public void shortest() {
        ShortestWordDistanceII244 shortestWordDistanceII244 = new ShortestWordDistanceII244(
                new String[] {"practice", "makes", "perfect", "coding", "makes"});

        assertEquals(3, shortestWordDistanceII244.shortest("coding", "practice"));
    }
}