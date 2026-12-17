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
        ListNode temp=head;
        int count=0;
        if(head.next==null){
            return null;
        }
      
        while(temp!=null){
            temp=temp.next;
            count++;


        }
        temp=head;
        int s=count-n;
        if(count==n){
            return head.next;
        }
        for(int i=1;i<s;i++){
            temp=temp.next;

        }
        
        temp.next=temp.next.next;
        
        
        
        return head;
        
    }
}
