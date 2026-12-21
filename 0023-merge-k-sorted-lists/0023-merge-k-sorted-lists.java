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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0){return null;}
        ListNode dummyNode=new ListNode(-1); 
        PriorityQueue<ListNode> heap = new PriorityQueue<>((a, b) -> Integer.compare(a.val, b.val));

        // Add the head of each non-empty list to the heap
        for (ListNode node : lists) {
            if (node != null) {
                heap.offer(node);
            }
        }

        ListNode curr = dummyNode;
        while (!heap.isEmpty()) {
            ListNode node = heap.poll();
            curr.next = node;
            curr=curr.next;
            if (node.next != null) {
                heap.offer(node.next);
            }
        }
        return dummyNode.next;


    }
}