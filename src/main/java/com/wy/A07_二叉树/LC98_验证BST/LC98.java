package com.wy.A07_二叉树.LC98_验证BST;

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
    boolean ret = true;
    int prev = Integer.MIN_VALUE;

    public boolean isValidBST(TreeNode root) {
        traversal(root);
        return ret;
    }

    private void traversal(TreeNode node) {
        if (node == null)
            return;
        traversal(node.left);
        ret = ret && node.val > prev;
        prev = node.val;
        traversal(node.right);
    }
}

public class LC98 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode root = new TreeNode(5,
                new TreeNode(1),
                new TreeNode(4,
                        new TreeNode(3),
                        new TreeNode(6)));
        System.out.println(solution.isValidBST(root));
    }
}
