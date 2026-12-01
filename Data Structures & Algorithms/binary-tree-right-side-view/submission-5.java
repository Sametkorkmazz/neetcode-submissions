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
    record Node(TreeNode node, int depth) {}
    public List<Integer> rightSideView(TreeNode root) {
        if (root == null)
            return new ArrayList<>();
        Deque<Node> deque = new ArrayDeque<>();
        deque.push(new Node(root, 0));
        List<Integer> res = new ArrayList<>();
        while (!deque.isEmpty()) {
            Node curr = deque.pop();
            int depth = curr.depth();
            if (depth == res.size())
                res.add(curr.node().val);
            if (curr.node().left != null)
                deque.push(new Node(curr.node().left, depth + 1));
            if (curr.node().right != null)
                deque.push(new Node(curr.node().right, depth + 1));
        }
        return res;
    }
}
