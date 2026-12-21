class Solution {
    private record NodeInfo(int height, int maxDiameter) {}

    public int diameterOfBinaryTree(TreeNode root) {
        return dfs(root).maxDiameter();
    }

    private NodeInfo dfs(TreeNode root) {
        if (root == null) {
            return new NodeInfo(0, 0);
        }

        NodeInfo left = dfs(root.left);
        NodeInfo right = dfs(root.right);

        int currentHeight = 1 + Math.max(left.height(), right.height());
        int diameterThroughNode = left.height() + right.height();
        int maxDiameter =
            Math.max(diameterThroughNode, Math.max(left.maxDiameter(), right.maxDiameter()));

        return new NodeInfo(currentHeight, maxDiameter);
    }
}