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
    List<List<Integer>> ans;
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        ans=new ArrayList<>();
        int sum=0;
        List<Integer> temp=new ArrayList<>();
        solve(root, sum, targetSum, temp);
        return ans;
    }
     void solve(TreeNode root, int sum, int targetSum, List<Integer> temp){
        if(root==null){
            return;
        }
        sum+=root.val;
        temp.add(root.val);
        if(root.left==null && root.right==null){
            if(sum==targetSum){
                ans.add(new ArrayList<>(temp));
            }
                temp.remove(temp.size()-1);
                return;
            
        }
        solve(root.left, sum, targetSum, temp);
        solve(root.right, sum, targetSum, temp);
        temp.remove(temp.size()-1);
    }
}
