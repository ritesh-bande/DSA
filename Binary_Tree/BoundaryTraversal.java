/* Structure of a Binary Tree node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public ArrayList<Integer> boundaryTraversal(Node root) {
        // code here
        ArrayList<Integer> ans=new ArrayList<>();
        ans.add(root.data);
        if(root==null)return ans;
        if(root.left==null && root.right==null)return ans;
        leftBound(root.left,ans);
        leaf(root,ans);
        rightBound(root.right,ans);
        return ans;
    }
    void leftBound(Node root,ArrayList<Integer> ans){
        if(root==null)return;
        if(root.left==null && root.right==null)return;
        ans.add(root.data);
        if(root.left!=null)leftBound(root.left,ans);
        else leftBound(root.right,ans);
      
    }
    void leaf(Node root,ArrayList<Integer> ans){
        if(root==null)return;
        if(root.left==null && root.right==null){
        ans.add(root.data);
        }
        leaf(root.left,ans);
        leaf(root.right,ans);
        
    }
      void rightBound(Node root,ArrayList<Integer> ans){
        if(root==null)return;
        if(root.left==null && root.right==null)return;
        
        if(root.right!=null)rightBound(root.right,ans);
        else rightBound(root.left,ans);
        ans.add(root.data);
      
    }
}
