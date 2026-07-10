package com.wy.A07_二叉树.随想录.LC450_BST的删除操作;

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
    //递归函数的意义：返回以root为根节点的子树，删除key之后，树的根节点
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        if (root.val > key) {
            root.left = deleteNode(root.left, key);
            return root;
        } else if (root.val < key) {
            root.right = deleteNode(root.right, key);
            return root;
        } else {
            if (root.left == null && root.right == null) return null;
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            TreeNode successor = root.left;
            while (successor.right != null) {
                successor = successor.right;
            }
            root.left = deleteNode(root.left, successor.val);
            successor.left = root.left;
            successor.right = root.right;
            return successor;
        }
    }
}

public class LC450 {
    public static void main(String[] args) {

    }
}
