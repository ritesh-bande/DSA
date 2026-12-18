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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null){
            return head;
        }
        ListNode s=head;
        ListNode f=head;
        ListNode temp=head;
        int count=0;
        while(temp!=null){
            temp=temp.next;
            count++;
        }
        k=k%count;
        if(k==0){
            return head;
        }
        
        for(int i=1;i<=k+1;i++){
            f=f.next;
        }
        while(f!=null ){
            f=f.next;
            s=s.next;
        }
        ListNode a=s.next;
        s.next=null;
        ListNode p=a;
        while(p.next!=null){
            p=p.next;
        }
        p.next=head;
        return a;


        
    }
}
