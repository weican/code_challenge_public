package LeetCode.HashMap;

import java.util.LinkedList;
import java.util.Queue;
import java.util.TreeSet;

public class NumberofRecentCalls933 {

    Queue<Integer> q = new LinkedList<>();
    TreeSet<Integer> set = new TreeSet<>();

    public NumberofRecentCalls933() {
    }

    public  int ping(int t) {
        set.add(t);
        return set.tailSet(t -3000).size();
    }
    public int ping1(int t) {
        q.offer(t);

        while(q.peek() < t - 3000) {
            q.poll();
        }

        return q.size();
    }
}
