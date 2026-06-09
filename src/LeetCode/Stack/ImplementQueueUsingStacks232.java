package LeetCode.Stack;

import java.util.Stack;

public class ImplementQueueUsingStacks232 {

    private Stack<Integer> queue = new Stack<>();
    private Stack<Integer>  swap= new Stack<>();

    /** Initialize your data structure here. */
    public ImplementQueueUsingStacks232() {

    }

    /** Push element x to the back of queue. */
    public void push(int x) {

        while (!queue.empty())
            swap.push(queue.pop());

        queue.push(x);

        while(!swap.empty())
            queue.push(swap.pop());
    }

    /** Removes the element from in front of queue and returns that element. */
    public int pop() {

        return queue.pop();
    }

    /** Get the front element. */
    public int peek() {

        return queue.peek();
    }

    /** Returns whether the queue is empty. */
    public boolean empty() {
        return queue.isEmpty();
    }
}
