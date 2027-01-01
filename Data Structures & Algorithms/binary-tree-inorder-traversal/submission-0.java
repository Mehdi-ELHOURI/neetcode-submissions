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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        inOrderDfs(root, res);
        return res;
    }

    private void inOrderDfs(TreeNode root, List<Integer> list) {
        if (root == null) {
            return;
        }
        inOrderDfs(root.left, list);
        list.add(root.val);
        inOrderDfs(root.right, list);
    }
}