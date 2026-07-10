package com.wy.A07_二叉树.LC236_二叉树的最近公共祖先;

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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left == null && right == null) {
            return null;
        } else if (left == null) {
            return right;
        } else if (right == null) {
            return left;
        } else {
            return root;
        }
    }
}

public class LC236 {
    public static void main(String[] args) {
        Solution solution = new Solution();
        TreeNode node8 = new TreeNode(8);
        TreeNode node1 = new TreeNode(1, new TreeNode(0), node8);
        TreeNode root = new TreeNode(3,
                new TreeNode(5,
                        new TreeNode(6),
                        new TreeNode(2)),
                node1);
        System.out.println(solution.lowestCommonAncestor(root, node1, node8).val);
    }
}
