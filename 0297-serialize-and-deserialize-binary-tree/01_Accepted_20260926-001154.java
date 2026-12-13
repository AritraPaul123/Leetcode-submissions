/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb=new StringBuilder();
        Queue<TreeNode> queue=new LinkedList<>();
        if(root==null){
            return "null";
        }
        queue.offer(root);
        while(!queue.isEmpty()){
            TreeNode node=queue.poll();
            if(node!=null){
            sb.append(node.val);
            sb.append(" ");
            queue.offer(node.left);
            queue.offer(node.right);
            }else{
               sb.append("null"); 
               sb.append(" ");
            }
        }
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        Queue<TreeNode> queue=new LinkedList<>();
        String[] data1=data.split(" ");
        if(data1[0].equals("null")){
            return null;
        }
        TreeNode node=new TreeNode(Integer.parseInt(data1[0]));
        queue.offer(node);
        int i=1;
        while(i<data1.length){
            TreeNode node1=queue.poll();
            if(!data1[i].equals("null")){
                node1.left=new TreeNode(Integer.parseInt(data1[i]));
                queue.offer(node1.left);
            }
            i++;
            if(!data1[i].equals("null")){
                TreeNode newNode=new TreeNode(Integer.parseInt(data1[i]));
                node1.right=newNode;
                queue.offer(newNode);
            }
            i++;
        }
        return node;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));