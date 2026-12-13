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
    TreeNode prev=null;
    int minDist=Integer.MAX_VALUE;
    public int minDiffInBST(TreeNode root) {
        if(root==null){
            return Integer.MAX_VALUE;
        }
        if(root.left!=null){
            minDiffInBST(root.left);
            //minDist=Math.min(lsd, minDist);
        }
        if(prev!=null){
            minDist=Math.min(minDist, root.val-prev.val);
        }
        prev=root;
        if(root.right!=null){
            minDiffInBST(root.right);
            //minDist=Math.min(rsd, minDist);
        }
        return minDist;
    }
}