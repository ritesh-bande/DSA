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
        ListNode s=head;
        ListNode f=head;
        ListNode p=head;
  
       
        while(f!=null && f.next!=null){
            f=f.next.next;
            s=s.next;
            
            if(f==s){
                while(p!=s){
                p=p.next;
                s=s.next;
                }
                return p;
            }
        }

            
        
      
        
        
    
        return null;
     
        
    }
}
