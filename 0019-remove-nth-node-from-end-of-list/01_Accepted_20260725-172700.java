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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode f=head, s=head;
        if(head==null || head.next==null){
            return null;
        }
        for(int i=0;i<n+1;i++){
            if(f==null){
                head=head.next;
                return head;
            }
            f=f.next;
        }
        while(f!=null){
            s=s.next;
            f=f.next;
        }
        s.next=s.next.next;
        return head;
    }
}