package org.review.kata;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyHashMap30Test {
    private MyHashMap30 map;


    @Test
    public void testPutAndGet() {
        MyHashMap30 map = new MyHashMap30();
        map.put(1, 10);
        map.put(2, 20);
        map.put(3, 30);

        assertEquals(10, map.get(1));
        assertEquals(20, map.get(2));
        assertEquals(30, map.get(3));
        assertEquals(-1, map.get(4));  // key 4 doesn't exist
    }

    @Test
    public void testUpdateValue() {
        MyHashMap30 map = new MyHashMap30();
        map.put(1, 10);
        map.put(1, 15);  // update the value for key 1
        map.put(1, 20);  // update the value for key 1
        map.put(1, 25);  // update the value for key 1

        assertEquals(25, map.get(1));
    }

    @Test
    public void testRemove() {
        MyHashMap30 map = new MyHashMap30();
        map.put(1, 10);
        map.put(2, 20);
        map.put(3, 30);

        map.remove(2);
        assertEquals(-1, map.get(2));  // key 2 should be removed
        assertEquals(10, map.get(1));
        assertEquals(30, map.get(3));

        map.remove(1);
        assertEquals(-1, map.get(1));  // key 1 should be removed

        map.remove(3);
        assertEquals(-1, map.get(3));  // key 3 should be removed
    }

    @Test
    public void testRemoveNonExistingKey() {
        MyHashMap30 map = new MyHashMap30();
        map.put(1, 10);
        map.put(2, 20);

        map.remove(3);  // key 3 doesn't exist, should not affect existing keys
        assertEquals(10, map.get(1));
        assertEquals(20, map.get(2));
    }

    @Test
    public void testCollisionHandling() {
        MyHashMap30 map = new MyHashMap30();
        int hashTableSize = 1000000;

        // These keys will collide if the hash table size is 1000000
        map.put(1, 10);
        map.put(1 + hashTableSize, 20);
        map.put(1 + 2 * hashTableSize, 30);

        assertEquals(10, map.get(1));
        assertEquals(20, map.get(1 + hashTableSize));
        assertEquals(30, map.get(1 + 2 * hashTableSize));
    }
}