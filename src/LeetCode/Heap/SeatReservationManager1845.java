package LeetCode.Heap;

import java.util.PriorityQueue;
import java.util.Queue;

public class SeatReservationManager1845 {

    Queue<Integer> queue;
    int max;
    public SeatReservationManager1845(int n) {
        // 利用优先级队列自动排序，队头的元素就是最小的
        queue = new PriorityQueue<>();
        // 利用优先级队列自动排序，队头的元素就是最小的
        for(int i = 1; i <= n; i++){
            queue.offer(i);
        }
    }

    public int reserve() {
        // 拿出队头元素（最小）
        return queue.poll();
    }

    public void unreserve(int seatNumber) {
        queue.offer(seatNumber);
    }
}
