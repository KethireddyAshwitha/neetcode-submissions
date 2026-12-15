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
    static int count = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        count = 0;
        int val = diameter(root);
        return count;
    }
    public int diameter(TreeNode root){
        if(root == null)return 0;

        int left = 1 + diameter(root.left);
        int right = 1 + diameter(root.right);
       
        count = Math.max(count, (left + right - 2));
        return Math.max(left, right);
    }
}
