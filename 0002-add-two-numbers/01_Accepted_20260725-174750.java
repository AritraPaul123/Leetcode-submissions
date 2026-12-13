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
    public ListNode addTwoNumbers(ListNode f1, ListNode f2) {
        int carry=0;
        ListNode head=null, last=null;
        while(f1!=null || f2!=null){
            int sum=carry;
            if(f1!=null){
                sum+=f1.val;
                f1=f1.next;
            }
            if(f2!=null){
                sum+=f2.val;
                f2=f2.next;
            }
            int res=sum%10;
            carry=sum/10;
            if(head==null){
                head=new ListNode(res);
                last=head;
            }else{
                last.next=new ListNode(res);
                last=last.next;
            }
        }
        if(carry>0){
            last.next=new ListNode(carry);
            last=last.next;
        }
        return head;
    }
}