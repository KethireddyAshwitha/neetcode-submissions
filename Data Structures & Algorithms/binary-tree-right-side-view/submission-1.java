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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        depth(root, 1, list);
        return list;

        /*if(root == null)return list;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        int j = 1;
        while(!queue.isEmpty()){
            int size = queue.size();

            for(int i = 0; i < size; i++){
                TreeNode node = queue.poll();

                if(list.size() < j){
                    list.add(node.val);
                }

                if(node.right != null){
                    queue.add(node.right);
                }

                if(node.left != null){
                    queue.add(node.left);
                }
            }
            j++;

        }

        return list;*/
    }
    public void depth(TreeNode root, int depth, List<Integer> list){
        if(root == null)return;
        
        if(list.size() < depth){
            list.add(root.val);
        }
        depth(root.right, depth+=1, list);
        depth(root.left, depth, list);

    }
}




