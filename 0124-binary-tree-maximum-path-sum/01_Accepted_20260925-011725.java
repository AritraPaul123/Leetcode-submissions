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
    int maxSum=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        solve(root);
        return maxSum;
    }
    public int solve(TreeNode root){
        if(root==null){
            return 0;
        }
        int lsum=solve(root.left);
        int rsum=solve(root.right);
        int koi_ek_acha=Math.max(lsum, rsum)+root.val;
        int only_root_acha=root.val;
        int dono_acha=lsum+rsum+root.val;
        maxSum=Math.max(koi_ek_acha, Math.max(only_root_acha, Math.max(dono_acha, maxSum)));
        return Math.max(koi_ek_acha, only_root_acha);
    }
}