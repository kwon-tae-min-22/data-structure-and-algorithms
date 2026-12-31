package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.util.TreeTestUtils;
import org.study.algorithm.TreeNode;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class BSTtraversalTest {

    private TreeNode root1;
    private TreeNode root2;
    private BSTtraversal traversal;

    @BeforeEach
    void setUp() {
        traversal = new BSTtraversal();

        // Construct the tree
        //        1
        //      /   \
        //     2     3
        //    / \   / \
        //   4   5 6   7
        root1 = new TreeNode(1);
        root1.left = new TreeNode(2);
        root1.left.left = new TreeNode(4);
        root1.left.right = new TreeNode(5);
        root1.right = new TreeNode(3);
        root1.right.left = new TreeNode(6);
        root1.right.right = new TreeNode(7);

    }

    @Test
    void testPreorder() {
        List<Integer> expected1 = Arrays.asList(1, 2, 4, 5, 3, 6, 7);
        List<Integer> actual1 = new ArrayList<>();
        traversal.preorder(root1, actual1);
        assertEquals(expected1, actual1);
    }

    @Test
    void testInorder() {
        List<Integer> expected1 = Arrays.asList(4, 2, 5, 1, 6, 3, 7);
        List<Integer> actual1 = new ArrayList<>();
        traversal.inorder(root1, actual1);
        assertEquals(expected1, actual1);
    }

    @Test
    void testPostorder() {
        List<Integer> expected1 = Arrays.asList(4, 5, 2, 6, 7, 3, 1);
        List<Integer> actual1 = new ArrayList<>();
        traversal.postorder(root1, actual1);
        assertEquals(expected1, actual1);
    }

    @Test
    void testLevelOrder() {
        List<Integer> expected1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7);
        List<Integer> actual1 = traversal.levelOrder(root1);
        assertEquals(expected1, actual1);
    }
}