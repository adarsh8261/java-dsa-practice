package LinkedList;

/*
 * Problem: Remove Nth Node From End of List
 * LeetCode: https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 *
 * Approach:
 * Use two pointers and a dummy node.
 * Move fast ahead by n + 1 positions.
 * Then move both pointers until fast reaches null.
 * The slow pointer will be just before the node to remove.
 *
 * Time Complexity: O(L)
 * Space Complexity: O(1)
 *
 * L = number of nodes in the linked list.
 */

public class RemoveNthNodeFromEnd {

    public ListNode removeNthFromEnd(ListNode head, int n) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode fast = dummy;
        ListNode slow = dummy;

        for (int i = 0; i <= n; i++) {
            fast = fast.next;
        }

        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;

        return dummy.next;
    }
}
