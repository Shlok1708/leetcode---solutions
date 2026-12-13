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
class Solution {
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        // 1. Count total nodes in the linked list
        int length = 0;
        ListNode curr = head;
        while (curr != null) {
            length++;
            curr = curr.next;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // 2. Iteratively merge sublists of size 1, 2, 4, 8, ...
        for (int size = 1; size < length; size <<= 1) {
            ListNode prev = dummy;
            curr = dummy.next;

            while (curr != null) {
                // Split off first sublist of length `size`
                ListNode left = curr;
                ListNode right = split(left, size);

                // Split off second sublist of length `size` and advance `curr`
                curr = split(right, size);

                // Merge left and right, then attach to `prev`
                prev.next = merge(left, right);

                // Move `prev` to the tail of the newly merged segment
                while (prev.next != null) {
                    prev = prev.next;
                }
            }
        }

        return dummy.next;
    }

    // Splits `head` after `size` nodes and returns the head of the remaining list
    private ListNode split(ListNode head, int size) {
        if (head == null) {
            return null;
        }

        for (int i = 1; i < size && head.next != null; i++) {
            head = head.next;
        }

        ListNode secondHead = head.next;
        head.next = null;
        return secondHead;
    }

    // Standard two-pointer merge for two sorted singly linked lists
    private ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }

        tail.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}