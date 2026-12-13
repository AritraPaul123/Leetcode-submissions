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

class Pair{
    TreeNode node;
    int index;
    public Pair(TreeNode node, int index){
        this.node=node;
        this.index=index;
    }
}
class Solution {
    int maxWidth;
    public int widthOfBinaryTree(TreeNode root) {
        LinkedList<Pair> queue=new LinkedList<>();
        queue.offer(new Pair(root, 0));
        while(!queue.isEmpty()){
            int currLvlSize=queue.size();
            int stIdx=queue.peekFirst().index;
            int endIdx=queue.peekLast().index;
            maxWidth=Math.max(maxWidth, endIdx-stIdx+1);
            for(int i=0;i<currLvlSize;i++){
                Pair currPair=queue.poll();
                int idx=currPair.index;
                if(currPair.node.left!=null){
                    queue.offer(new Pair(currPair.node.left, 2*idx+1));
                }
                if(currPair.node.right!=null){
                    queue.offer(new Pair(currPair.node.right, 2*idx+2));
                }
        }
    }
    return maxWidth;
}
}