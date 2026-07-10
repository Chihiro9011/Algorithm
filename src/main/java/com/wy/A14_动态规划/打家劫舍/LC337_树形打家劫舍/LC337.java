package com.wy.A14_动态规划.打家劫舍.LC337_树形打家劫舍;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    public TreeNode(int val) {
        this.val = val;
    }

    public TreeNode() {
    }
}

//复杂度n
class Solution {
    public int rob(TreeNode root) {
        int[] ret = traversal(root);
        return Math.max(ret[0], ret[1]);
    }

    private int[] traversal(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }
        int[] left = traversal(node.left);
        int[] right = traversal(node.right);
        int[] curr = new int[2];
        curr[0] = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        curr[1] = node.val + left[0] + right[0];
        return curr;
    }
}

public class LC337 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(3,
                new TreeNode(2,
                        null,
                        new TreeNode(3)),
                new TreeNode(3,
                        null,
                        new TreeNode(1)));
        System.out.println(solution.rob(root));
    }
}
