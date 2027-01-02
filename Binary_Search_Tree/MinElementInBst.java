/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;
    Node(int data) {
        this.data = data;
        left = right = null;
    }
}
*/

class Solution {
    public int minValue(Node root) {
        // code here
       if(root==null)return Integer.MAX_VALUE;
        return Math.min(root.data,minValue(root.left));
            
            
    }
}
