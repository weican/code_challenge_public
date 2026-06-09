package LeetCode.LinkedList;

/*
第一步，我们先让一个指针 p1 指向链表的头节点 head，然后走 k 步
第二步，用一个指针 p2 指向链表头节点 head：
第三步，让 p1 和 p2 同时向前走，p1 走到链表末尾的空指针时走了 n - k 步，
p2 也走了 n - k 步，也就是链表的倒数第 k 个节点：
这样，只遍历了一次链表，就获得了倒数第 k 个节点 p2。
 */
public class RemoveNthNodeFromEndofList19 {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // 虚拟头结点
        ListNode dummy = new ListNode(-1);
        dummy.next = head;
        // 删除倒数第 n 个，要先找倒数第 n + 1 个节点
        ListNode x = findFromEnd(dummy, n+1);
        // 删掉倒数第 n 个节点
        x.next = x.next.next;
        return dummy.next;
    }

    ListNode findFromEnd(ListNode head, int k) {
        ListNode p1 = head;
        // p1 先走 k 步
        for (int i = 0; i < k; i++) {
            p1 = p1.next;
        }
        ListNode p2 = head;
        // p1 和 p2 同时走 n - k 步
        while(p1 != null) {
            p2 = p2.next;
            p1 = p1.next;
        }
        // p2 现在指向第 n - k 个节点
        return p2;

    }
}
