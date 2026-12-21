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
    HashMap<Integer, Integer> map = new HashMap<>();
    int index = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
       int n = inorder.length;

       for(int i = 0; i < n; i++){
         map.put(inorder[i], i);
       }

        return build(preorder, 0, n-1);
    }
    public TreeNode build(int[] preorder, int left, int right){
        if(left > right)return null;

        TreeNode node = new TreeNode(preorder[index++]);
        int val = map.get(node.val);

        node.left = build(preorder, left, val-1);
        node.right = build(preorder, val+1, right);

        return node;
    }
}







