package LeetCode.DFS_BFS;

import java.util.*;

public class KeysAndRooms841
{

    /*
    There are N rooms and you start in room 0.  Each room has a distinct number in 0, 1, 2, ..., N-1,
    and each room may have some keys to access the next room.

Formally, each room i has a list of keys rooms[i], and each key rooms[i][j] is an integer in [0, 1, ..., N-1]
where N = rooms.length.  A key rooms[i][j] = v opens the room with number v.

Initially, all the rooms start locked (except for room 0).

You can walk back and forth between rooms freely.

Return true if and only if you can enter every room.

Example 1:

Input: [[1],[2],[3],[]]
Output: true
Explanation:
We start in room 0, and pick up key 1.
We then go to room 1, and pick up key 2.
We then go to room 2, and pick up key 3.
We then go to room 3.  Since we were able to go to every room, we return true.
Example 2:

Input: [[1,3],[3,0,1],[2],[0]]
Output: false
Explanation: We can't enter the room with number 2.
Note:

1 <= rooms.length <= 1000
0 <= rooms[i].length <= 1000
The number of keys in all rooms combined is at most 3000.
     */

    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        /*
        Ans: Recursive 進入每一個list，然後繼續往下個們前進，直到最終再回來，並且用set 紀錄經過的door
        只要比較一開始的door 與visited door 數量就可知道

        也可以使用递归的解法来做，还是使用 HashSet 来记录访问过的房间，递归函数还需要传进当前的房间，还有 HashSet，
        首先将当前房间加入 HashSet，然后遍历此房间中的所有钥匙，如果其对应的房间没有访问过，则调用递归函数，参见代码如下：
         */

        Set<Integer> visited = new HashSet<Integer>();
        addKey(0, rooms, visited);

        System.out.println(visited);
        System.out.println(rooms);
        return visited.size() == rooms.size();

    }

    private void addKey(int key, List<List<Integer>> rooms, Set<Integer> visited) {
        visited.add(key);
        for(int k : rooms.get(key)) {
            if(!visited.contains(k))
                addKey(k, rooms, visited);
        }

        return;
    }
    /*
    这道题给了我们一些房间，房间里有一些钥匙，用钥匙可以打开对应的房间，说是起始时在房间0，问最终是否可以打开所有的房间。
    这是一道典型的有向图的遍历的题，邻接链表都已经建立好了，这里直接遍历就好了，这里先用 BFS 来遍历。使用一个 HashSet 来记录访问过的房间，先把0放进去，
    然后使用 queue 来辅助遍历，同样将0放入。之后进行典型的 BFS 遍历，取出队首的房间，然后遍历其中的所有钥匙，若该钥匙对应的房间已经遍历过了，
    直接跳过，否则就将钥匙加入 HashSet。此时看若 HashSet 中的钥匙数已经等于房间总数了，直接返回 true，因为这表示所有房间已经访问过了，
    否则就将钥匙加入队列继续遍历。最后遍历结束后，就看 HashSet 中的钥匙数是否和房间总数相等即可，参见代码如下：


     */
    public boolean canVisitAllRooms2(List<List<Integer>> rooms) {
        //BFS
        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);
        int unlocked = 1;
        //Either array ot set;
//        boolean[] visited = new boolean[rooms.size()];
        Set<Integer> set = new HashSet<>();
        set.add(0);
//        visited[0] = true;

        while(!queue.isEmpty()) {
            int room = queue.poll();
            for(int key : rooms.get(room)) {
                if(!set.contains(key)){
                    set.add(key);
                    queue.add(key);
                    unlocked++;
                }
            }
        }

        return unlocked == rooms.size();

    }
}
