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
    class Pair{
        int level;
        TreeNode node;
        Pair(TreeNode node, int level){
            this.node=node;
            this.level=level;
        }
    }
    public List<List<Integer>> levelOrder(TreeNode node) {
        Queue<Pair> queue=new LinkedList<>();
        if(node==null){
            return Collections.emptyList();
        } 
        List<List<Integer>> ans=new ArrayList<>();
        queue.offer(new Pair(node, 1));
        while(!queue.isEmpty()){
            Pair top=queue.poll();
            addToAnswer(ans, top);
            if(top.node.left!=null){
                queue.offer(new Pair(top.node.left, top.level+1));
            }
            if(top.node.right!=null){
                queue.offer(new Pair(top.node.right, top.level+1));
            }
        }
        return ans;       
    }
    private void addToAnswer(List<List<Integer>> ans, Pair top){
        if(top.level>ans.size()){
            ans.add(new ArrayList<>());
        }
        ans.get(top.level-1).add(top.node.val);
    }
}