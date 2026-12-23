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
    private static ListNode getMid(ListNode head){
        ListNode slow=head,fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next; //+1
            fast=fast.next.next; //+2
        }return slow;
    }
    public boolean isPalindrome(ListNode head) {
        //approach : get midnode , reverse rightLL part , check both part 
        ListNode midNode=getMid(head);

        ListNode prev=null,curr=midNode,next=null; //reversing the rightpartLL
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        ListNode leftT=head; //leftLL head
        ListNode rightT=prev; //rightLL head

        while(rightT!=null){
            if(leftT.val!=rightT.val){
                return false;
            }
            leftT=leftT.next;
            rightT=rightT.next;
        }return true;
    }
}