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
     public ListNode reverse(ListNode head) {
        ListNode p=null;
        ListNode c=head;
        ListNode f=head;
        while(c!=null){
            f=c.next;
            c.next=p;
            p=c;
            c=f;
        }
        return p;
        

        
    }
    public int pairSum(ListNode head) {
        int count=0;
        ListNode s=head;
        ListNode f=head;
        while(f.next!=null && f.next.next!=null){
            s=s.next;
            f=f.next.next;
        }
        ListNode head2=s.next;
        s.next=null;
        head2=reverse(head2);
        ListNode i=head;
        ListNode j=head2;
        int sum=0;
        while(j!=null){
            sum=i.val+j.val;
            count=Math.max(sum,count);
            i=i.next;
            j=j.next;
        }
        return count;

        
    }
}
