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
    public ListNode reverse(ListNode head){
        ListNode f=head;
        ListNode c=head;
        ListNode p=null;
        while(c!=null){
            f=c.next;
            c.next=p;
            p=c;
            c=f;

        }
        return p;
    }
    public ListNode removeNodes(ListNode head) {
        if(head==null || head.next==null)return head;
        ListNode r=reverse(head);
        ListNode i=r;
        ListNode j=r.next;
        ListNode d=i;
    
        
        while(j!=null){
            if(j.val<i.val){
                j=j.next;
            }
            else{
                i=j;
                d.next=j;
                d=d.next;
                j=j.next;
            } 
            
        }
        d.next=null;
        
        return reverse(i);

        
    }
}
