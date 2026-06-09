package LeetCode.LinkedList;

import LeetCode.Palidrome.ListNode;
import org.junit.Test;

public class RemoveDuplicatesFromSortedList83Test {

    @Test
    public void deleteDuplicates() {
        RemoveDuplicatesFromSortedList83 removeDuplicatesFromSortedList83
                = new RemoveDuplicatesFromSortedList83();

        ListNode listNode = new ListNode(1);
        listNode.setNext(new ListNode(1));
        listNode.next.setNext(new ListNode(2));
        listNode.next.next.setNext(new ListNode(3));
        listNode.next.next.next.setNext(new ListNode(3));

        ListNode node = removeDuplicatesFromSortedList83.deleteDuplicates(listNode);

        while (node != null) {
            System.out.println(node.val);
            node = node.next;
        }
    }
}