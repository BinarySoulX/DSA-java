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
    public ListNode oddEvenList(ListNode head) {
        ListNode oddNodeStart=new ListNode(-1); //dummy node for odd
        ListNode evenNodeStart=new ListNode(-1); //dummy node for even
        ListNode tempOdd=oddNodeStart,tempEven=evenNodeStart;
        int pass=1;
        for(ListNode curr=head;curr!=null;curr=curr.next){
            if(pass%2==1){
                tempOdd.next=curr;
                tempOdd=tempOdd.next;
            }
            else{
                tempEven.next=curr;
                tempEven=tempEven.next;
            }
            ++pass;
        }
        tempEven.next=null; //for avoiding previous link of the LL
        tempOdd.next=evenNodeStart.next;

        return oddNodeStart.next;
    }
}