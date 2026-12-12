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
public class Solution { //Floyd's Tortoise & Hare Algo.
    public ListNode detectCycle(ListNode head) {
        ListNode slow=head,fast=head;
        boolean cycle=false;
        while(fast!=null && fast.next!=null){
            slow=slow.next; //+1
            fast=fast.next.next; //+2
            if(slow==fast){cycle=true;break;}
        }
        if(cycle){
            slow=head;
            while(slow!=fast){
                slow=slow.next;
                fast=fast.next;
            }
            return fast;
        }
        else{return null;}
    }
}