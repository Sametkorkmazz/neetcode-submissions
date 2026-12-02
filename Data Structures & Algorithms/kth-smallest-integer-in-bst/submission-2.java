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
    int count = 1;
    int val = -1;
    public int kthSmallest(TreeNode root, int k) {
        dfs(root, k);
        return val;
    }

    public void dfs(TreeNode root, int k) {
        if (root == null)
            return;
        dfs(root.left, k);
        if (count++ == k) {
            val = root.val;
            return;
        }
        dfs(root.right, k);
    }
}
