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
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1) return head;

        ListNode dummy = new ListNode(0, head);
        ListNode prevGroupTail = dummy;

        while (true) {
            ListNode kthNode = getKthNode(prevGroupTail, k);
            if (kthNode == null) break;

            ListNode groupHead = prevGroupTail.next;
            ListNode nextGroupHead = kthNode.next;

            reverseSegment(groupHead, nextGroupHead);

            prevGroupTail.next = kthNode;
            prevGroupTail = groupHead;
        }

        return dummy.next;
    }

    private ListNode getKthNode(ListNode startBeforeGroup, int k) {
        ListNode curr = startBeforeGroup;
        for (int step = 0; step < k && curr != null; step++) {
            curr = curr.next;
        }
        return curr;
    }

    private void reverseSegment(ListNode groupHead, ListNode stopNode) {
        ListNode prev = stopNode;
        ListNode curr = groupHead;

        while (curr != stopNode) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
    }
}