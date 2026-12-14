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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        if(root == null) return new ArrayList<>();
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> arr =new ArrayList<>();
        sum(arr,root,targetSum,list);
        return list;
    }
    public void sum(List<Integer> arr,TreeNode root,int targetSum,List<List<Integer>> list){
        if(root == null) return;
        arr.add(root.val);

        if(root.left == null && root.right == null &&  targetSum == root.val){
            list.add(new ArrayList<>(arr));
        }
        sum(arr, root.left ,targetSum - root.val, list);
        sum(arr, root.right, targetSum - root.val, list);
        arr.remove(arr.size() - 1);
    }
}