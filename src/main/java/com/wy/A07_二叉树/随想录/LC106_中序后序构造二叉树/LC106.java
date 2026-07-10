package com.wy.A07_二叉树.随想录.LC106_中序后序构造二叉树;

import java.util.HashMap;
import java.util.Map;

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

//复杂度n
class Solution {
    Map<Integer, Integer> map = new HashMap<>();

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        for (int i = 0; i < inorder.length; i++) {
            map.put(inorder[i], i);
        }
        return build(inorder, postorder, 0, inorder.length - 1, 0, postorder.length - 1);
    }

    private TreeNode build(int[] inorder, int[] postorder, int iLeft, int iRight, int pLeft, int pRight) {
        if (pLeft > pRight) return null;
        if (pLeft == pRight) return new TreeNode(postorder[pLeft]);
        TreeNode root = new TreeNode(postorder[pRight]);
        int idx = map.get(root.val);
        root.left = build(inorder, postorder, iLeft, idx - 1, pLeft, idx - iLeft + pLeft - 1);
        root.right = build(inorder, postorder, idx + 1, iLeft, idx - iLeft + pLeft, pRight - 1);
        return root;
    }
}

public class LC106 {
    public static void main(String[] args) {

    }
}
