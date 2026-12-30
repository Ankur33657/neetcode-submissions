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
        int curr=1+Math.max(left,right);
        mx=Math.max(mx,curr);
        return curr-1;

    }
    public int maxDepth(TreeNode root) {
        mx=0;
        solve(root);
        return mx;
    }
}
