package org.review.wrong_answer_archive;

public class LongestUnivaluePath {

    private int value = 0;

    public int longestUnivaluePath(TreeNode root) {
        calculate(root);
        return value;
    }

    private int calculate(TreeNode node) {
        if (node == null) return 0;
        int left = 0;
        int right = 0;

        if (node.left != null) {
            if (node.val == node.left.val) {
                left = calculate(node.left);
                value = Math.max(value, left);
            }
        }

        if (node.right != null) {
            if (node.val == node.right.val) {
                right = calculate(node.right);
                value = Math.max(value, right);
            }
        }

        return 1 + Math.max(left, right);
    }
}
