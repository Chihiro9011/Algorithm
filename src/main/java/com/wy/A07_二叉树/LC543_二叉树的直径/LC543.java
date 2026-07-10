package com.wy.A07_二叉树.LC543_二叉树的直径;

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
    int ret = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        int length = getLength(root);
        return ret;
    }

    private int getLength(TreeNode node) {
        if (node == null) return -1;
        int left = getLength(node.left);
        int right = getLength(node.right);
        ret = Math.max(ret, left + right + 2);
        return Math.max(left, right) + 1;
    }
}

public class LC543 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4),
                        new TreeNode(5)),
                new TreeNode(3));
        System.out.println(solution.diameterOfBinaryTree(root));
    }
}
