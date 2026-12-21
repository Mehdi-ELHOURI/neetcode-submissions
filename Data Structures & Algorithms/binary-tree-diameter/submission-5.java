class Solution {
    private record NodeInfo(int height, int diameter) {}

    public int diameterOfBinaryTree(TreeNode root) {
        return dfs(root).diameter();
    }

    private NodeInfo dfs(TreeNode node) {
        if (node == null) {
            return new NodeInfo(0, 0);
        }
        NodeInfo left = dfs(node.left), right = dfs(node.right);
        int height = 1 + Math.max(left.height(), right.height());
        int pathThroughNode = left.height() + right.height();
        int diameter = Math.max(pathThroughNode, Math.max(left.diameter(), right.diameter()));
        return new NodeInfo(height, diameter);
    }
}