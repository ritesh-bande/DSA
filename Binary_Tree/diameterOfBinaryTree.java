/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    static int max;
    public int level(TreeNode root){
        if(root==null)return 0;

        int ll=level(root.left);
        int rl=level(root.right);
        max=Math.max(max,rl+ll);
        return 1+Math.max(rl,ll);

    }
    public int diameterOfBinaryTree(TreeNode root){
        max=0;
        if(root==null)return max;
        level(root);
        return max;


        
    }
}
