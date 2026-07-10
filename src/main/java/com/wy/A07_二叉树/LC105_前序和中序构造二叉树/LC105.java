package com.wy.A07_二叉树.LC105_前序和中序构造二叉树;

import java.util.HashMap;
import java.util.Map;

//复杂度n，n是树的节点数量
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
    Map<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return build(preorder, inorder, 0, preorder.length - 1, 0, inorder.length - 1);
    }

    private TreeNode build(int[] preorder, int[] inorder, int pLeft, int pRight, int iLeft, int iRight) {
        if (pLeft == pRight) {
            return new TreeNode(preorder[pLeft]);
        }
        if (pLeft > pRight) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[pLeft]);//根节点是前序遍历的第一个
        int idx = map.get(preorder[pLeft]);//找到根节点的值在中序遍历中的索引，之前是左子树的中序，之后是右子树的中序
        root.left = build(preorder, inorder, pLeft + 1, pLeft + idx - iLeft, iLeft, idx - 1);
        root.right = build(preorder, inorder, pLeft + idx - iLeft + 1, pRight, idx + 1, iRight);
        return root;
    }
}

public class LC105 {
    static void traversal(TreeNode root) {
        if (root == null)
            return;
        System.out.print(root.val + " ");
        traversal(root.left);
        traversal(root.right);
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};
        TreeNode root = solution.buildTree(preorder, inorder);
        traversal(root);
    }
}
