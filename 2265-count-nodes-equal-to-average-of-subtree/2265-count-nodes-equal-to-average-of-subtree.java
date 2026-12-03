class Solution {
    int ans = 0;
    public int averageOfSubtree(TreeNode root) {
        if (root == null) return 0;
        dfs(root);
        return ans;
    }
    static int sum(TreeNode root) {
        if (root == null) return 0;
        return root.val + sum(root.left) + sum(root.right);
    }
    static int nods(TreeNode root) {
        if (root == null) return 0;
        return 1 + nods(root.left) + nods(root.right);
    }
    void dfs(TreeNode root) {
        if (root == null) return;
        int s = sum(root);
        int c = nods(root);
        int avg = s / c;
        if (avg == root.val) {
            ans++;
        }
        dfs(root.left);
        dfs(root.right);
    }
}
