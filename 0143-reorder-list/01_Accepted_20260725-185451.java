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
    public void reorderList(ListNode head) {
        ListNode slow=head, fast=head;
        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode secondHalf=slow.next;
        slow.next=null;
        ListNode head2=reverse(secondHalf);
        ListNode f=head, s=head2;
        while(s!=null){
            ListNode temp1=f.next;
            ListNode temp2=s.next;
            f.next=s;
            s.next=temp1;
            f=temp1;
            s=temp2;
        }
    }
    private ListNode reverse(ListNode head){
        ListNode prev=null, current=head;
        while(current!=null){
            ListNode temp=current.next;
            current.next=prev;
            prev=current;
            current=temp;
        }
        return prev;
    }
}