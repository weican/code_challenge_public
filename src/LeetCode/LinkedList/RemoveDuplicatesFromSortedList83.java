package LeetCode.LinkedList;

import LeetCode.Palidrome.ListNode;

public class RemoveDuplicatesFromSortedList83 {
    // 2
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null) return head;
        ListNode right = head;

        while(right.next != null)  {

            if(right.next.val == right.val) {
                right.next = right.next.next;
            } else {
                right = right.next;
            }

        }

        return head;
    }
}
