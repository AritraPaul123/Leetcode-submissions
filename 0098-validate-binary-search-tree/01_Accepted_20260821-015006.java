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
    public boolean isValidBST(TreeNode node) {
        return isValid(node, null, null);
    }
    private boolean isValid(TreeNode node, Integer lower, Integer higher){
        if(node==null){
            return true;
        }
        if((lower!=null && node.val<=lower) || (higher!=null && node.val>=higher)){
            return false;
        }
        return isValid(node.left, lower, node.val) && isValid(node.right, node.val, higher);
    }
}