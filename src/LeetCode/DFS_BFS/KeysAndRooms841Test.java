package LeetCode.DFS_BFS;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

public class KeysAndRooms841Test {

    @Test
    public void canVisitAllRooms() {
        KeysAndRooms841 keysAndRooms841 = new KeysAndRooms841();

        List<List<Integer>> rooms = new ArrayList<List<Integer>>();

        rooms.add(List.of(1));
        rooms.add(List.of(2));
        rooms.add(List.of(3));
        rooms.add(List.of());
        assertEquals(true, keysAndRooms841.canVisitAllRooms2(rooms));

        rooms = new ArrayList<List<Integer>>();
        rooms.add(List.of(1,3));
        rooms.add(List.of(3,0,1));
        rooms.add(List.of(2));
        rooms.add(List.of(0));
        assertEquals(false, keysAndRooms841.canVisitAllRooms2(rooms));


        rooms = new ArrayList<List<Integer>>();
        rooms.add(List.of(4));
        rooms.add(List.of(3));
        rooms.add(List.of());
        rooms.add(List.of(2,5,7));
        rooms.add(List.of(1));
        rooms.add(List.of());
        rooms.add(List.of(8,9));
        rooms.add(List.of());
        rooms.add(List.of());
        rooms.add(List.of(6));
        assertEquals(false, keysAndRooms841.canVisitAllRooms2(rooms));
    }
}