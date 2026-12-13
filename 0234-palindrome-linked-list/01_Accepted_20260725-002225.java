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
    public boolean isPalindrome(ListNode head) {
        if(head==null || head.next==null){
            return true;
        }
        int n=findLength(head);
        int revPoint=n/2;
        if(n%2!=0){
            revPoint=(n/2)+1;
        }
        ListNode head1=head;
        ListNode prevPoint=findKthNode(head, revPoint-1);
        ListNode revPointNode=findKthNode(head, revPoint);
        ListNode head2=reverse(prevPoint, revPointNode);
        while(head1!=null && head2!=null){
            if(head1.val!=head2.val){
                return false;
            }
            head1=head1.next;
            head2=head2.next;
        }
        return true;
    }
    private int findLength(ListNode head){
        int length=0;
        ListNode current=head;
        while(current!=null){
            current=current.next;
            length++;
        }
        return length;
    }
    private ListNode findKthNode(ListNode head, int k){
        ListNode current=head;
        for(int i=0;i<k;i++){
            current=current.next;
        }
        return current;
    }
    private ListNode reverse(ListNode prev, ListNode head){
        ListNode first=head;
        ListNode second=head.next;
        while(first!=null && second!=null){
            ListNode temp=second.next;
            second.next=first;
            first=second;
            second=temp;
        }
        prev.next=first;
        head.next=null;
        return first;
    }
}