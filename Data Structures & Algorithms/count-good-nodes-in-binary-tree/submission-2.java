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
    record Pair(TreeNode node, int max){}
    public int goodNodes(TreeNode root) {
        int total = 0;
        Deque<Pair> deque = new ArrayDeque<>();
        deque.offer(new Pair(root, root.val));
        while(!deque.isEmpty()){
            Pair pair = deque.poll();
            TreeNode node = pair.node();
            int max = pair.max();
            total += (node.val >= max ? 1 : 0);
            if(node.left != null) deque.offer(new Pair(node.left, Math.max(max, node.val)));
            if(node.right != null) deque.offer(new Pair(node.right, Math.max(max, node.val)));

        }
        return total;
    }
}
