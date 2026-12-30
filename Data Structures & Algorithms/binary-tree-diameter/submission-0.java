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
    private static int mx=0;
    public static int solve(TreeNode root){
        if(root==null)return 0;
        int left=0,right=0;
        if(root.left!=null){
            left=1+solve(root.left);
        }
        if(root.right!=null){
            right=1+solve(root.right);
        }
        mx=Math.max(mx,left+right);
        return Math.max(left,right);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        mx=0;
        solve(root);
        return mx;
    }
}
