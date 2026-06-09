package LeetCode.LinkedList;
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */


import LeetCode.Palidrome.ListNode;
public class Partition86 {
    public ListNode partition(ListNode head, int x) {
        // 存放小于 x 的链表的虚拟头结点
        ListNode dummay1 = new ListNode(-1);
        // 存放大于等于 x 的链表的虚拟头结点
        ListNode dummay2 = new ListNode(-1);
        // p1, p2 指针负责生成结果链表
        ListNode p1 = dummay1, p2 = dummay2;
        ListNode p = head;
        // p 负责遍历原链表，类似合并两个有序链表的逻辑
        // 这里是将一个链表分解成两个链表
        while (p != null) {
            if (p.val >= x) {
                p2.next = p;
                p2 = p2.next;
            } else {
                p1.next = p;
                p1 = p1.next;
            }

            ListNode temp = p.next;
            p.next = null;
            p = temp;


        }

        p1.next = dummay2.next;
        return dummay1.next;
    }
}
