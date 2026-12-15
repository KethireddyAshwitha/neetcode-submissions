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
    public boolean isBalanced(TreeNode root) {
        boolean[] arr = new boolean[1];
        arr[0] = true;
       
        int val = checkBalance(root, arr);
        checkBalance(root, arr);

        return arr[0];
    }
    public int checkBalance(TreeNode root, boolean[] arr){
        if(root == null)return 0;

        int left =  1 + checkBalance(root.left, arr);
        int right = 1 + checkBalance(root.right, arr);

        if((left > right && (left - right) > 1) || (right > left && (right - left) > 1)){
            arr[0] = false;
        }

        
        return Math.max(left, right);
    }
}





