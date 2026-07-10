package com.wy.A07_二叉树.LC108_有序数组转换为平衡BST;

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
    public TreeNode sortedArrayToBST(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private TreeNode build(int[] nums, int i, int j) {
        if (i > j) return null;
        else if (i == j) return new TreeNode(nums[i]);
        int m = i + (j - i) / 2;
        TreeNode node = new TreeNode(nums[m]);
        node.left = build(nums, i, m - 1);
        node.right = build(nums, m + 1, j);
        return node;
    }
}

public class LC108 {
    static void traversal(TreeNode root) {
        if (root == null) return;
        traversal(root.left);
        System.out.println(root.val);
        traversal(root.right);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {10, -3, 0, 5, 9};
        TreeNode root = solution.sortedArrayToBST(nums);
        traversal(root);
    }
}
