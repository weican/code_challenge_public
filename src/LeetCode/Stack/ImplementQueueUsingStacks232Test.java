package LeetCode.Stack;

import org.junit.Test;

import static org.junit.Assert.*;

public class ImplementQueueUsingStacks232Test {

    ImplementQueueUsingStacks232 implementQueueUsingStacks232 = new ImplementQueueUsingStacks232();

    @Test
    public void test() {
        implementQueueUsingStacks232.push(1);
        implementQueueUsingStacks232.push(2);
        implementQueueUsingStacks232.push(3);

        assertEquals(1, implementQueueUsingStacks232.pop());
        assertEquals(2, implementQueueUsingStacks232.peek());
    }


}