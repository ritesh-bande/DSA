class Solution {
    public int rangeSumBST(TreeNode root, int low, int high) {
        if (root == null) return 0;

        // Current node is smaller than low -> skip left subtree, search right
        if (root.val < low) {
            return rangeSumBST(root.right, low, high);
        }

        // Current node is larger than high -> skip right subtree, search left
        if (root.val > high) {
            return rangeSumBST(root.left, low, high);
        }

        // Current node is within [low, high] -> add its value and search both subtrees
        return root.val + rangeSumBST(root.left, low, high) + rangeSumBST(root.right, low, high);
    }
}
