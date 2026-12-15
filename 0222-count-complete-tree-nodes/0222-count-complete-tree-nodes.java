class Solution {
    public int countNodes(TreeNode root) {
        if (root == null) return 0;

        int leftHeight = getHeight(root, true);
        int rightHeight = getHeight(root, false);

        if (leftHeight == rightHeight) {
            return (1 << leftHeight) - 1;
        }

        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    private int getHeight(TreeNode node, boolean goLeft) {
        int height = 0;
        while (node != null) {
            height++;
            node = goLeft ? node.left : node.right;
        }
        return height;
    }
}