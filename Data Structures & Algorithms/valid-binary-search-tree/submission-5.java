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
    TreeNode root;
    int leftNode;
    int rightNode;
    
    public Pair(TreeNode root, int leftNode, int rightNode){
        this.root = root;
        this.leftNode = leftNode;
        this.rightNode = rightNode;
    }
 }

class Solution {
    public boolean isValidBST(TreeNode root) {
        
        Queue<Pair> queue = new LinkedList<>();
        queue.add(new Pair(root, Integer.MIN_VALUE, Integer.MAX_VALUE));
    
        while(!queue.isEmpty()){
            int size = queue.size();

            for(int i = 0; i < size; i++){
                Pair pair = queue.poll();
                
                TreeNode node = pair.root;
                int left = pair.leftNode;
                int right = pair.rightNode;

                if(node.left != null){
                    if(node.val <= node.left.val || node.left.val <= left  || node.left.val >= right)return false;
                    queue.add(new Pair(node.left, left, node.val));
                }
                if(node.right != null){
                    if(node.val >= node.right.val || node.right.val <= left || node.right.val >= right)return false;
                    queue.add(new Pair(node.right, node.val, right));
                }
            }
        }

        return true;    
    }
}
















