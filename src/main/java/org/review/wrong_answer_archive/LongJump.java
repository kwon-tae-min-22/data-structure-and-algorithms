package org.review.wrong_answer_archive;

import org.study.parksangkhil.TreeNode;

public class LongJump {
    int size = 0;
    public long solution(int n) {
        TreeNode root = new TreeNode(0);
        dfs(root, n, 0);
        return size;
    }

    public TreeNode dfs(TreeNode node, int n, int k) {
        if (k == n) {
            size++;
            return new TreeNode(0);
        } else if (k > n) {
            return new TreeNode(0);
        }

        TreeNode left = new TreeNode(1);
        TreeNode right = new TreeNode(2);

        node.left = dfs(left, n, left.val + k);
        node.right = dfs(right, n, right.val + k);

        return node;
    }
}