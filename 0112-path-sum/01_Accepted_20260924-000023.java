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
    boolean solve(TreeNode root, int sum, int targetSum){
        if(root==null){
            return false;
        }
        sum+=root.val;
        if(root.left==null && root.right==null){
            if(sum==targetSum){
                return true;
            }else{
                return false;
            }
        }
        boolean lp=solve(root.left, sum, targetSum);
        boolean rp=solve(root.right, sum, targetSum);
        return lp||rp;
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {
        int sum=0;
        return solve(root, sum, targetSum);
    }
}