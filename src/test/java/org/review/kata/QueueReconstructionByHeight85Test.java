package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QueueReconstructionByHeight85Test {
    private QueueReconstructionByHeight85 queueReconstruction;

    @BeforeEach
    void setUp() {
        queueReconstruction = new QueueReconstructionByHeight85();
    }

    @Test
    void reconstructQueue() {
        int[][] people1 = {{7,0}, {4,4}, {7,1}, {5,0}, {6,1}, {5,2}};
        int[][] expected1 = {{5,0}, {7,0}, {5,2}, {6,1}, {4,4}, {7,1}};

        // 풀이 메서드에서 정렬 기준이 잘못되면 아래와 같은 잘못된 output 이 나온다.
        int[][] people2 = {{9,0},{7,0},{1,9},{3,0},{2,7},{5,3},{6,0},{3,4},{6,2},{5,2}};
        // not => [[3,0],[6,0],[7,0],[5,2],[3,4],  `[6,2],[5,3]`  ,[2,7],[9,0],[1,9]]
        int[][] expected2 = {{3,0},{6,0},{7,0},{5,2},{3,4},{5,3},{6,2},{2,7},{9,0},{1,9}};

        int[][] result1 = queueReconstruction.reconstructQueue(people1);
        int[][] result2 = queueReconstruction.reconstructQueue(people2);

        assertArrayEquals(expected1, result1);
        assertArrayEquals(expected2, result2);
    }
}