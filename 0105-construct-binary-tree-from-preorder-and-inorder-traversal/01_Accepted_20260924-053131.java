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
    int preIdx=0;
    public int search(int preIdx, int[] inorder){
        for(int i=0;i<inorder.length;i++){
            if(inorder[i]==preIdx){
                return i;
            }
        }
        return -1;
    }
    public TreeNode build(int[] preorder, int[] inorder, int left, int right){
        if(left>right){
            return null;
        }
        TreeNode root=new TreeNode(preorder[preIdx]);
        int inIdx=search(preorder[preIdx], inorder);
        preIdx++;
        root.left=build(preorder, inorder, left, inIdx-1);
        root.right=build(preorder, inorder, inIdx+1, right);
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return build(preorder, inorder, 0, inorder.length-1);
    }
}