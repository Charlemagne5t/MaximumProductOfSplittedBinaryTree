class Solution {
    public int maxProduct(TreeNode root) {
        long mod = 1_000_000_007;
        TreeNode temp = root;
        dfs(temp);
        int sum = root.val;

        long[] max = {0};
        inorder(root, max, sum);

        return (int) (max[0] % mod);
    }

    void inorder(TreeNode node, long[] max, int sum) {

        if (node == null) {
            return;
        }
        inorder(node.left, max, sum);
        max[0] = Math.max(max[0], 1L * node.val * (sum - node.val));
        inorder(node.right, max, sum);
    }


    int dfs(TreeNode node) {
        if (node == null) {
            return 0;
        }
        node.val += dfs(node.left);
        node.val += dfs(node.right);

        return node.val;


    }
}