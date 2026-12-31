package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.study.algorithm.TreeNode;
import org.util.TreeTestUtils;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BSTtoGST1038Test {
    private BSTtoGST1038 bsTtoGST1038;

    @BeforeEach
    void setUp() {
        bsTtoGST1038 = new BSTtoGST1038();
    }

    @Test
    void bstToGst() {
        TreeNode root = TreeTestUtils.buildTree(new Integer[] {
                4,1,6,0,2,5,7,null,null,null,3,null,null,null,8
        });
        TreeNode node = bsTtoGST1038.bstToGst(root);
        TreeNode expected = TreeTestUtils.buildTree(new Integer[] {
                30,36,21,36,35,26,15,null,null,null,33,null,null,null,8
        });

        List<Integer> test1 = TreeTestUtils.treeToList(root);
        List<Integer> test2 = TreeTestUtils.treeToList(node);
        System.out.println(test1);
        System.out.println(test2);

        boolean result = TreeTestUtils.isSameTree(node, expected);
        assertTrue(result);
    }
}