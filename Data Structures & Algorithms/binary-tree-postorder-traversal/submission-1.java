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
    public List<Integer> postorderTraversal(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        Deque<Boolean> shouldProcess = new ArrayDeque<>();
        TreeNode curr = root;
        List<Integer> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        stack.push(root);
        shouldProcess.push(false);
        while (!stack.isEmpty()) {
            curr = stack.pop();
            if (shouldProcess.pop()) {
                result.add(curr.val);
            } else {
                stack.push(curr);
                shouldProcess.push(true);

                if (curr.right != null) {
                    stack.push(curr.right);
                    shouldProcess.push(false);
                }
                if (curr.left != null) {
                    stack.push(curr.left);
                    shouldProcess.push(false);
                }
            }
        }
        return result;
    }
}