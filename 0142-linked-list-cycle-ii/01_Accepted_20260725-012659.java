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
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow=head, fast=head;
        //Detect cycle
        if(head==null || head.next==null){
            return null;
        }
        while(true){
           if(slow!=null && fast!=null && fast.next!=null){
                slow=slow.next;
                fast=fast.next.next;
                if(slow==fast){
                    ListNode third=head;
                    while(third!=fast){
                        third=third.next;
                        fast=fast.next;
                    }
                    return third;
                }
            }else{
                return null;
            }
        }
    }
}