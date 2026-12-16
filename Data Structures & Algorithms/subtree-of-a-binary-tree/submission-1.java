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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
       Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while(!queue.isEmpty()){
            TreeNode node = queue.poll();

            if(node.val == subRoot.val){
                boolean flag = isSame(node, subRoot);
                if(flag)return true;
            }

            if(node.left != null){
                queue.add(node.left);
            }
            if(node.right != null){
                queue.add(node.right);
            }
        }
        return false;

    }
    public boolean isSame(TreeNode root, TreeNode subRoot){
        if((root == null && subRoot != null) || (root != null && subRoot == null))return false;
        if(root == null && subRoot == null)return true;
        if(root.val != subRoot.val)return false;

        boolean left = isSame(root.left, subRoot.left);
        boolean right = isSame(root.right, subRoot.right);

        return left && right;
    }
    public TreeNode getFirstNode(TreeNode root, TreeNode subRoot){
        if(root == null)return null;

        if(root.val == subRoot.val){
           return root;
        }
        TreeNode node = null;
        
        node = getFirstNode(root.left, subRoot);
        
        if(node == null)
        node = getFirstNode(root.right, subRoot);

        return node;
    }
}











