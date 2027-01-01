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
    public TreeNode buildTree(int[] in, int[] post) {
        
     int n = in.length;
        return build(0, n - 1, 0, n - 1, in, post);
    }

    public TreeNode build(int inlo, int inhi, int postlo, int posthi, int in[], int post[]) {
        if (postlo > posthi || inlo > inhi) return null;

        int val = post[posthi];
        TreeNode root = new TreeNode(val);

        int r = 0;
        for (int i = inlo; i <= inhi; i++) {
            if (in[i] == val) {
                r = i;
                break;
            }
        }

        int cnt = r - inlo;

        root.left = build(inlo, r - 1, postlo, postlo + cnt - 1, in, post);
        root.right = build(r + 1, inhi, postlo + cnt, posthi - 1, in, post);

        return root;
    }
}
