//package org.review;
//
//public class ArrayLinkedList2<E> {
//    class Node<E> {
//        private E data;     // 객체 값 자체를 의미함
//        private int next;   // 리스트의 뒤쪽 포인터, 인덱스와는 별개이다. 포인터의 개념임
//        private int dnext;  // free list (지워질 목록의 리스트) 에서 뒤쪽의 포인터를 가리킨다
//
//        // data 와 next 를 설정
//        void set(E data , int next ) {
//            this.data = data;
//            this.next = next;
//        }
//    }
//
//    /**
//     * Node[] n: 리스트의 본체
//     * size: 리스트의 용량을 뜻함 (가장 큰 데이터의 수를)
//     * max: 사용중인 꼬리 record
//     * head: 머리 노드
//     * crnt: 선택 노드
//     * deleted: 프리 리스트의 머리 노드
//     * NULL: 다음 노드 없거나 데이터가 가득 찼을 때의 상태값
//     */
//    private Node[] n;
//    private int size;
//    private int max;
//    private int head;
//    private int crnt;
//    private int deleted;
//    private static final int NULL = -1;
//
//    // 생성자
//    private ArrayLinkedList2(int capacity) {
//        head = crnt = max = deleted = NULL;
//        try {
//            n = new Node[capacity];
//            for (int i = 0; i < capacity; i++) {
//                n[i] = new Node<E> ();
//            }
//            size = capacity;
//        } catch (OutOfMemoryError e) {
//            size = 0;
//        }
//    }
//
//    private int getInsertIndex() {
//        if (deleted == NULL) {
//            if (max < size) {
//                return ++max;
//            } else { return NULL; }
//        } else {
//            int rec = deleted;
//            deleted = n[rec].dnext;
//            return rec;
//        }
//    }
//
//    private void deleteIndex(int idx) {
//        if (deleted == NULL) {
//            deleted = idx;
//            n[idx].dnext = NULL;
//        } else {
//            int rec =
//        }
//    }
//
//}
