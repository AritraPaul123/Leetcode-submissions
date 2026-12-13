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
        public int level;
        public TreeNode node;
        public Pair(int level, TreeNode node){
            this.level=level;
            this.node=node;
        }
    }
    public int maxLevelSum(TreeNode root) {
        Map<Integer, Integer> map=new HashMap<>();
        Queue<Pair> queue=new LinkedList<>();
        int maxLevel=1;
        queue.offer(new Pair(1, root));
        while(!queue.isEmpty()){
            Pair pair=queue.poll();
            if(!map.containsKey(pair.level)){
                map.put(pair.level, 0);
            }
            map.put(pair.level, map.get(pair.level)+pair.node.val);
            if(pair.node.left!=null){
                queue.offer(new Pair(pair.level+1, pair.node.left));
            }
            if(pair.node.right!=null){
                queue.offer(new Pair(pair.level+1, pair.node.right));
            }
            maxLevel=Math.max(pair.level, maxLevel);
        }
        int maxSumLevel=1;
        int maxSum=-100000;
        for(int i=1;i<=maxLevel;i++){
            if(map.get(i)>maxSum){
                maxSum=map.get(i);
                maxSumLevel=i;
            }
        }
        return maxSumLevel;
    }
}