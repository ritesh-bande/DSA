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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode s=head;
        ListNode f=head;
        ListNode p=head;
        for(int i=1;i<=k;i++){
            // if(f==null){
            //     return -1;
            // }
            f=f.next;
        }
        while(f!=null){
            f=f.next;
            s=s.next;
            
        }
        for(int i=1;i<k;i++){
            
            p=p.next;
        }
        int temp=s.val;
        s.val=p.val;
        p.val=temp;

        return head;

        

        

        
    }
}
