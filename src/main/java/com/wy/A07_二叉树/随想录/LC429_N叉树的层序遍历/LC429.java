package com.wy.A07_二叉树.随想录.LC429_N叉树的层序遍历;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

class TreeNode {
    int val;
    List<TreeNode> children;

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, List<TreeNode> children) {
        this.val = val;
        this.children = children;
    }

}

//复杂度n
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ret = new ArrayList<>();
        if (root == null) return ret;
        Deque<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            List<Integer> level = new ArrayList<>();
            int levelSize = queue.size();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                for (TreeNode child : node.children) {
                    queue.offer(child);
                }
            }
            ret.add(level);
        }
        return ret;
    }
}

public class LC429 {
    public static void main(String[] args) {

    }
}
