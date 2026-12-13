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
    public int kthSmallest(TreeNode node, int k) {
        List<Integer> elements=new ArrayList<>();
        inOrder(node, elements);
        return elements.get(k-1);
    }
    private static void inOrder(TreeNode node, List<Integer> elements){
        if(node.left!=null){
            inOrder(node.left, elements);
        }
        elements.add(node.val);
        if(node.right!=null){
            inOrder(node.right, elements);
        }
    }
}