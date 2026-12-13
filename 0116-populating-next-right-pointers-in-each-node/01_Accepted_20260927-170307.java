/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    Node prev=null;
    public Node connect(Node root) {
        if(root==null || root.left==null){
            return root;
        }
        Queue<Node> queue=new LinkedList<>();
        queue.offer(root);
        queue.offer(null);
        while(!queue.isEmpty()){
            Node curr=queue.poll();
            if(curr==null){
                if(queue.size()==0){
                    break;
                }else{
                    queue.offer(null);
                }
            }else{
            if(curr.left!=null){
                queue.offer(curr.left);
            }
            if(curr.right!=null){
                queue.offer(curr.right);
            }
        if(prev!=null){
            prev.next=curr;
        }
        }
        prev=curr;
        }
        return root;
    }
}