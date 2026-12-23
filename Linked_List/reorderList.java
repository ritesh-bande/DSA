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
    public void reorderList(ListNode head) {
        if(head==null || head.next==null)return;
        ListNode dummy=new ListNode(-1);
        ListNode d=dummy;
        ListNode k=head;
        ListNode s=head;
        ListNode f=head;
        while(f.next!=null && f.next.next!=null){
            s=s.next;
            f=f.next.next;
        }
        ListNode a=s.next;
        s.next=null;
        a=reverse(a);
      while (a != null) {
        ListNode temp1 = k.next;
        ListNode temp2 = a.next;

        k.next = a;      // Link first-half node to second-half node
        a.next = temp1;  // Link second-half node to the next first-half node

        k = temp1;       // Advance both pointers
        a = temp2;
      }
        d.next=k;
        return;

        
    }
}"
