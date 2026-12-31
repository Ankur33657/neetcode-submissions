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
    private static boolean isBalance=true;
    private static int solve(TreeNode root){
        if(!isBalance)return 0;
        if(root==null)return 0;
        int left=0,right=0;
        if(root.left!=null){
            left=solve(root.left);
        }
        if(root.right!=null){
            right=solve(root.right);
        }
        if(Math.abs(left-right)>1){
            isBalance=false;
        }
        return 1+Math.max(left,right);
    }
    public boolean isBalanced(TreeNode root) {
        isBalance=true;
        if(root==null)return true;
         solve(root);
         return isBalance;
    }
}
