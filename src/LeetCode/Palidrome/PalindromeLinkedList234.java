
package LeetCode.Palidrome;

import java.util.List;

public class PalindromeLinkedList234 {
    /*
    Given a singly linked list, determine if it is a palindrome.

Example 1:

Input: 1->2
Output: false
Example 2:

Input: 1->2->2->1
Output: true
Follow up:
Could you do it in O(n) time and O(1) space?


Ans: 我們可以用2 pointer 把list 分成兩段，並且把right 的那一端reverse 然後再比較。
This can be solved by reversing the 2nd half and compare the two halves. Let's start with an example [1, 1, 2, 1].

In the beginning, set two pointers fast and slow starting at the head.

1 -> 1 -> 2 -> 1 -> null
sf
(1) Move: fast pointer goes to the end, and slow goes to the middle.

1 -> 1 -> 2 -> 1 -> null
          s          f
(2) Reverse: the right half is reversed, and slow pointer becomes the 2nd head.

1 -> 1    null <- 2 <- 1
h                      s
(3) Compare: run the two pointers head and slow together and compare.

1 -> 1    null <- 2 <- 1
     h            s


     */



    public boolean isPalindrome(ListNode head) {
        ListNode fast = head, slow = head;

        while( fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        if(fast != null) { // odd nodes: let right half smaller
            slow = slow.next;
        }

        slow = reverse(slow);
        fast = head;

        while (slow != null) {
            if(fast.val != slow.val) {
                return false;
            }
            fast = fast.next;
            slow = slow.next;
        }

        return true;
    }

    ListNode reverse(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return  prev;
    }


    /*
    IDEA:
-pointer at front.
-pointer at end. (head goes to end)
-tart comparing once head is at end and recursion back
     */
    ListNode node;

    public boolean isPalindrome2(ListNode head) {
        if (head == null) return true;
        if (node == null) node = head;   //node points at front

        boolean bool = isPalindrome(head.next); //send head to end

        if (head.val == node.val)    //compare the front and end nodes
            node = node.next;
        else
            bool = false;

        return bool;
    }
}
