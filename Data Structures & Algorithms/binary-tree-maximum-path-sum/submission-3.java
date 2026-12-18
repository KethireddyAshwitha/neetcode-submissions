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
    int max = Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
        int m = getMaxSum(root);

        if(m == 0 && max < 0)return max;

        return Math.max(max, m);
    }
    public int getMaxSum(TreeNode root){
        if(root == null)return 0;

       int left =  root.val + getMaxSum(root.left);
       int right =  root.val + getMaxSum(root.right);

       max = Math.max(max, (left + right - root.val ));

      return Math.max(left, Math.max(right, 0));
      
    }
}















