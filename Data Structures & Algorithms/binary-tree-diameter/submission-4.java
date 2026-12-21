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

    private record NodeInfo(int height, int maxDiameter) {}
    
    public int diameterOfBinaryTree(TreeNode root) {
        return dfs(root).maxDiameter;
    }

    private NodeInfo dfs(TreeNode root) {
        if (root == null) {
            return new NodeInfo(0, 0);
        }
        NodeInfo left = dfs(root.left), right = dfs(root.right);
        int height = 1 + Math.max(left.height, right.height);
        int diameter = left.height + right.height;
        int maxDiameter = Math.max(diameter, Math.max(left.maxDiameter, right.maxDiameter));
        return new NodeInfo(height, maxDiameter);
    }
}
