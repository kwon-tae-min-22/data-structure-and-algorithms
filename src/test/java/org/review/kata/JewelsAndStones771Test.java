package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JewelsAndStones771Test {
    private JewelsAndStones771 jewelsAndStones771;

    @BeforeEach
    void setUp() {
        jewelsAndStones771 = new JewelsAndStones771();
    }

    @Test
    void numJewelsInStones() {
        assertEquals(3, jewelsAndStones771.numJewelsInStones("aA", "aAAbbbb"));
        assertEquals(0, jewelsAndStones771.numJewelsInStones("z", "ZZ"));
        assertEquals(0, jewelsAndStones771.numJewelsInStones("", ""));
    }
}