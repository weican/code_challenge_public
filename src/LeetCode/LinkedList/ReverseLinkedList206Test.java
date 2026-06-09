package LeetCode.LinkedList;


import org.junit.Test;

import javax.swing.*;

public class ReverseLinkedList206Test {
    @Test
    public void reverseList() {

        ListNode listNode = new ListNode(1);
        listNode.next = new ListNode(2);
//        listNode.next.next = new ListNode(3);
//        listNode.next.next.next = new ListNode(4);
//        listNode.next.next.next.next = new ListNode(5);


        ReverseLinkedList206 reverseLinkedList206 = new ReverseLinkedList206();
        ListNode nodes = reverseLinkedList206.reverseList(listNode);
        while(true) {
            System.out.printf(" " + nodes.val);
            nodes = nodes.next;
            if(nodes == null) break;
        }
    }
}