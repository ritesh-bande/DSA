class Solution {
    public void dfs(TreeNode root, List<String> arr, List<String> ans) {
        if (root == null) return;
        
        
        arr.add(String.valueOf(root.val));
        
        if (root.left == null && root.right == null) {
           
            ans.add(String.join("->", arr));
        }
        
        dfs(root.left, arr, ans);
        dfs(root.right, arr, ans);
      
        arr.remove(arr.size() - 1);
    }

    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        List<String> arr = new ArrayList<>();
        dfs(root, arr, ans);
        
        return ans;
    }
}
