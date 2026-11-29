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
    private int count;
    private int ans;
    private boolean found;
    public int kthSmallest(TreeNode root, int k) {
        count = 0;
        ans = -1;
        found = false;
        inorder(root, k);
        return ans;
    }
    private void inorder(TreeNode root, int k) {
        if (root == null || found) {
            return;
        }
        inorder(root.left, k);
        if (found) {
            return;
        }
        count++;
        if (count == k) {
            ans = root.val;
            found = true;
            return;
        }
        inorder(root.right, k);
    }
}