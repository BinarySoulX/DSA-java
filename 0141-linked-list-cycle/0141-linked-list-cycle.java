/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {  //Floyd's Algo. (logic)
    public boolean hasCycle(ListNode head) { //Phase 1 
        ListNode slow=head,fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next; //+1
            fast=fast.next.next; //+2
            if(slow==fast){return true;}
        }return false;
    }
}