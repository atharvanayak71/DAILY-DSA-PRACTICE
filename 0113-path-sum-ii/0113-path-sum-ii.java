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
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        int sum = 0;
        ArrayList<Integer> temp = new ArrayList<>();

        checkSum(root, targetSum, temp, sum);
        return result;
    }
    public void checkSum(TreeNode root, int targetSum, ArrayList<Integer> temp, int sum){
        if(root == null){
            return;
        }
        sum += root.val;
        temp.add(root.val);
        if(root.left == null && root.right == null){
            if(sum == targetSum){
                result.add(new ArrayList<>(temp));
            }
            //return;
        }
        else{
            checkSum(root.left, targetSum, temp, sum);
            checkSum(root.right, targetSum, temp, sum);
        }
        temp.remove(temp.size()-1);
    }
}