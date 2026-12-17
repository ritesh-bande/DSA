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
    public ListNode deleteMiddle(ListNode head) {
        if(head==null || head.next==null){
            return null;
        }
        ListNode s=head;
        ListNode f=head;
        ListNode p=head;
        int count=0;
        while(f!=null && f.next!=null){
            p=s;
            s=s.next;
            f=f.next.next;
            count++;
        }
        p.next=s.next;
        return head;
        

        
        
    }
}
