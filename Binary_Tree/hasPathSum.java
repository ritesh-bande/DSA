
class Solution {
    public boolean hasPathSum(TreeNode root, int tar) {
        if(root==null)return false;
        if(root.left==null && root.right==null){
            if(tar==root.val)return true;
            else return false;
        }
        return hasPathSum(root.left,tar-root.val) || hasPathSum(root.right,tar-root.val);
        
    }
}
