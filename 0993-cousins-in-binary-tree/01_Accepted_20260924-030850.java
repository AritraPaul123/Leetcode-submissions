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
    class Triplet{
        TreeNode parent;
        TreeNode current;
        int level;
        public Triplet(TreeNode parent, TreeNode current, int level){
            this.parent=parent;
            this.current=current;
            this.level=level;
        }
    }
    public Triplet forX=null, forY=null;
    public boolean isCousins(TreeNode root, int x, int y) {
        Queue<Triplet> queue=new LinkedList<>();
        queue.offer(new Triplet(null, root, 1));
        while(!queue.isEmpty() && (forX==null || forY==null)){
            Triplet triplet=queue.poll();
            if(triplet.current.val==x){
                forX=triplet;
            }
            if(triplet.current.val==y){
                forY=triplet;
            }
            if(triplet.current.left!=null){
                queue.offer(new Triplet(triplet.current, triplet.current.left, triplet.level+1));
            }
            if(triplet.current.right!=null){
                queue.offer(new Triplet(triplet.current, triplet.current.right, triplet.level+1));
            }
        }
        if(forX.level==forY.level && forX.parent!=forY.parent){
            return true;
        }
        return false;
    }
}