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
    public TreeNode invertTree(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        if(root != null) { q.add(root); }
        while(!q.isEmpty()) {
            TreeNode n = q.poll();
            TreeNode left = n.left;
            TreeNode right = n.right;
            n.right = left;
            n.left = right;
            if(left != null) { q.add(left); }
            if(right != null) {q.add(right); }
        }
        return root;
    }
}
