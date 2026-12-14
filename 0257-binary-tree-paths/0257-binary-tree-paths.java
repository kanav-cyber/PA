class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> arr = new ArrayList<>();

        tree(root, arr, "");
        return arr;
    }

    public void tree(TreeNode root, List<String> arr, String Path) {
        if (root == null) return;

        if (Path.isEmpty()) {
            Path = Path + root.val;
        } else {
            Path = Path + "->" + root.val;
        }

        if (root.left == null && root.right == null) {
            arr.add(Path);
            return;
        }

        tree(root.left, arr, Path);
        tree(root.right, arr, Path);
    }
}
