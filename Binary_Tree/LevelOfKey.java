class Solution {
    /* Returns level of given data value */
    int getLevel(Node node, int key) {
        // Write your code here
        if(node==null){
            return 0;
        }
        if(node.data==key){
            return 1;
        }
        int left=getLevel(node.left,key);
        if(left!=0){
            return 1+left;
        }
        int right=getLevel(node.right,key);
        if(right!=0){
            return 1+right;
        }
        return 0;
    }
}
