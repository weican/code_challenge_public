package LeetCode.LinkedList;

public class ReverseLinkedList206 {

    public ListNode reverseList(ListNode head) {

        if(head == null || head.next == null)
            return head;

        ListNode last = reverseList(head.next);
        // head 下一個的下一個 = 反轉
        // 2 -> 3 -> x
        // 2 -> 3 -> 2 連回去2, 2.next.3.next = 2
        head.next.next = head;
        // 2.next = null, 把old next 取消
        head.next = null;
        return last;
    }
}
