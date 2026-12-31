package org.review.wrong_answer_archive;

public class ConvertArrToBST {
    public TreeNode sortedArrayToBST(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int center = nums.length / 2;

        TreeNode root = new TreeNode(nums[center]);

        int pl, pr;
        pl = center / 2;
        pr = (right - center) / 2;

        makeTree(pl, center, pr, nums, root);

        return root;
    }

    public void makeTree(int left, int center, int right, int[] nums, TreeNode parentNode) {
        TreeNode leftNode = new TreeNode(nums[left]);
        TreeNode rightNode = new TreeNode(nums[right]);
        parentNode.left = leftNode;
        parentNode.right = rightNode;

        int pl, pr;
        pl = (center - left) / 2 + left;
        pr = (right - center) / 2 + center;
        // Left
        // Right

    }
}
