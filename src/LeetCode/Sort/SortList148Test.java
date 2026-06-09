package LeetCode.Sort;

import LeetCode.Palidrome.ListNode;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class SortList148Test {

    @Test
    public void sortList() {
        SortList148 sortList148 = new SortList148();
        ListNode head = new ListNode(4);
        head.setNext(new ListNode(2));
        head.getNext().setNext(new ListNode(1));
        head.getNext().getNext().setNext(new ListNode(3));
        ListNode res = sortList148.sortList(head);
        ListNode point = res;
        int i = 1;
        while(point != null) {
            System.out.println(point.getVal());
            assertEquals(i++, point.getVal());
            point = point.getNext();
        }
    }
}