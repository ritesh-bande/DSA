/*Node structure
class Node {
    public int data;
    public Node left, right;

    public Node(int val) {
        data = val;
        left = right = null;
    }
};*/

class Solution {
    public int level(Node root){
        if(root==null)return 0;
        int left=level(root.left);
        int right=level(root.right);
        return 1+Math.max(left,right);
        
        
    }
    public int size(Node root){
        if(root==null)return 0;
        return 1+size(root.left)+size(root.right);
    }
    boolean isPerfect(Node root) {
        // code here
        int tl=level(root);
        int ts=size(root);
        if(ts==(Math.pow(2,tl)-1)){
            return true;
        }
        return false;
       
        
    }
}
