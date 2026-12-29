/* Structure of Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    // Constructor
    public Node(int val) {
        data = val;
        left = right = null;
    }
};*/

class Solution {
    // class Pair{
    //     Node node;
    //     int val;
    //     Pair(int val,Node node){
    //         this.val=val;
    //         this.node=node;
    //     }
    // }
    public ArrayList<Integer> levelOrder(Node root) {
        // code here
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        ArrayList<Integer> ans=new ArrayList<>();
        
        while(q.size()>0){
            Node f=q.remove();
            ans.add(f.data);
            if(f.left!=null)q.add(f.left);
            if(f.right!=null)q.add(f.right);
            
            
            
        }
        return ans;
    }
}
