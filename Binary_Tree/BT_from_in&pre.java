/* Structure of a Tree Node
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public static Node buildTree(int in[], int pre[]) {
        // code here
        int n=in.length;
        return build(0,n-1,0,n-1,in,pre);
        
    }
    public static Node build(int inlo,int inhi,int prelo,int prehi,int in[], int pre[]){
        if(prelo>prehi)return null;
        int val=pre[prelo];
        Node root=new Node(val);
        int r=0;
        for(int i=inlo;i<=inhi;i++){
            if(in[i]==val){
                r=i;
                break;
            }
        }
        int cnt=r-inlo;
        root.left=build(inlo,r-1,prelo+1,prelo+cnt,in,pre);
        root.right=build(r+1,inhi,prelo+cnt+1,prehi,in,pre);
        return root;
        
        
        
    }
}
