// Last updated: 21/12/2026, 09:59:47
1class Solution {
2    private int maxSum = Integer.MIN_VALUE;
3
4    public int maxPathSum(TreeNode root) {
5        dfs(root);
6        return maxSum;
7    }
8
9    private int dfs(TreeNode node) {
10        if (node == null) {
11            return 0;
12        }
13
14        int leftGain = Math.max(0, dfs(node.left));
15        int rightGain = Math.max(0, dfs(node.right));
16
17        int priceNewPath = node.val + leftGain + rightGain;
18        maxSum = Math.max(maxSum, priceNewPath);
19
20        return node.val + Math.max(leftGain, rightGain);
21    }
22}