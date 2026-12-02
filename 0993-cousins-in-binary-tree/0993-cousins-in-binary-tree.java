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
    public boolean isCousins(TreeNode root, int x, int y) {
        Queue<TreeNode> queue = new ArrayDeque<>();

        if(root == null) return false;
        
        queue.offer(root);
        while(!queue.isEmpty()){
            int size = queue.size();
            TreeNode parentX = null;
            TreeNode parentY = null;
            boolean foundX = false;
            boolean foundY = false;

            

            for(int i=0; i<size; i++){
                TreeNode node = queue.poll();

                if(node.left != null){
                    queue.offer(node.left);
                    if(node.left.val == x){
                        parentX = node;
                        foundX = true;
                    }
                     if(node.left.val == y){
                        parentY = node;
                        foundY = true;
                    }
                }
                if(node.right != null){
                    queue.offer(node.right);
                    if(node.right.val == y){
                        parentY = node;
                        foundY = true;
                    }
                     if(node.right.val == x){
                        parentX = node;
                        foundX = true;
                    }
                }
            }
            if(foundX && foundY){
                return parentX != parentY;
                }
                if(foundX || foundY){
                return false;
            }
        }
        return false;
    }
}