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
    // int max = 0;

    public int maxDepth(TreeNode root) {
        int max = 0;

        if (root == null) {
            return max;
        }
        int l = maxDepth(root.left);
        int r = maxDepth(root.right);
        max = 1 + Math.max(l, r);

        return max;
    }
}