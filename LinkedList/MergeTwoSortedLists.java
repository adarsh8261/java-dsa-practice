
package LinkedList;

/*
 * Problem: Merge Two Sorted Lists
 * LeetCode: https://leetcode.com/problems/merge-two-sorted-lists/
 *
 * Approach:
 * Use a dummy node and a current pointer.
 * Compare the nodes of both sorted lists and attach
 * the smaller node to the merged list.
 * Attach the remaining nodes when one list ends.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(1)
 *
 * n = length of list1
 * m = length of list2
 */

public class MergeTwoSortedLists {

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }

            current = current.next;
        }

        if (list1 != null) {
            current.next = list1;
        } else {
            current.next = list2;
        }

        return dummy.next;
    }
}
