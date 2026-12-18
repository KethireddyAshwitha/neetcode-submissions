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
    int cnt = 0;
    public int kthSmallest(TreeNode root, int k) {
        return smallest(root, k);
    }
    public int smallest(TreeNode root, int k){
        if(root == null)return -1;

        int left = smallest(root.left, k);
        cnt += 1;

        
        if(cnt == k){
           return root.val;
        }else if(cnt < k){
            return  smallest(root.right, k);
        }

        return left;
    }
}














