/*class Node
{
    int data;
    Node left, right;

    Node(int item)
    {
        data = item;
        left = right = null;
    }
}*/

class Solution {
    public ArrayList<ArrayList<Integer>> levelOrder(Node root) {
        //  code here
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        if(root==null)return ans;
     
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        while(q.size()>0){
            ArrayList<Integer> arr=new ArrayList<>();
            int currlevel=q.size();
            
            for(int i=0;i<currlevel;i++){
                Node f=q.remove();
                arr.add(f.data);
                if(f.left!=null)q.add(f.left);
                if(f.right!=null)q.add(f.right);
            }
            ans.add(arr);
            
        }
        return ans;
    }
}
