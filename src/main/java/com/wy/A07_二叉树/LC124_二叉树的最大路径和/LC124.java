package com.wy.A07_二叉树.LC124_二叉树的最大路径和;

//复杂度n
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode() {
    }

}

class Solution {
    int ret = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        int sum = getSum(root);
        return ret;
    }

    private int getSum(TreeNode node) {
        if (node == null)
            return 0;
        int left = getSum(node.left);
        int right = getSum(node.right);
        ret = Math.max(ret, left + right + node.val);
        return Math.max(Math.max(left, right) + node.val, 0);
    }
}

public class LC124 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3));
        System.out.println(solution.maxPathSum(root));
    }
}
