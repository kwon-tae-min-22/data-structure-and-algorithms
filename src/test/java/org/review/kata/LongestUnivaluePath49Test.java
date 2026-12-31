package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.study.algorithm.TreeNode;
import org.util.TreeTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class LongestUnivaluePath49Test {
    private LongestUnivaluePath49 longestUnivaluePath;
    @BeforeEach
    void setUp() {
        longestUnivaluePath = new LongestUnivaluePath49();
    }

    @Test
    void longestUnivaluePath() {
        TreeNode root1 = TreeTestUtils.buildTree(new Integer[] {5,4,5,1,1,null,5});
        TreeNode root2 = TreeTestUtils.buildTree(new Integer[] {1,4,5,4,4,null,5});
        /*
                    1
                  /   \
                1      2
               / \    / \
              1   2  2   1
                        / \
                       1   1
                      / \
                     1   1
         */
        TreeNode root3 = TreeTestUtils.buildTree(new Integer[] {1, 1, 2, 1, 2, 2, 1, null, null, null, null, null, null, 1, 1, 1, 1, null, null});

        int result1 = longestUnivaluePath.longestUnivaluePath(root1);
        int result2 = longestUnivaluePath.longestUnivaluePath(root2);
        int result3 = longestUnivaluePath.longestUnivaluePath(root3);

        assertEquals(2, result1);
        assertEquals(2, result2);
        assertEquals(3, result3);
    }
}