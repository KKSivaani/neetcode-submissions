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
    int ans = 0;
    public int dfs(TreeNode node,int maxSoFar){
        if(node==null){
            return 0;
        }
        int newMax = Math.max(node.val, maxSoFar);
        if(node.val==newMax){
            maxSoFar = newMax;
            ans++;
        }
        dfs(node.left, maxSoFar);
        dfs(node.right,maxSoFar);
        return ans;
    }
    public int goodNodes(TreeNode root) {
        return dfs(root,Integer.MIN_VALUE);
    }
}
