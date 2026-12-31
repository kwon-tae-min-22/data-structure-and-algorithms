package org.review.kata;

public class KthLargestElement215 {
    private int[] heapArray;
    private int capacity;
    private int cur = 0;

    public KthLargestElement215(int n) {
        capacity = n + 1;
        heapArray = new int[capacity];
    }

    public void insert(int x) {
        cur++;
        heapArray[cur] = x;
        percolateUp(cur);
    }

    public int extract() {
        if (cur == 0) return -1;
        int root = heapArray[1];
        heapArray[1] = heapArray[cur];
        cur--;
        percolateDown(1);
        return root;
    }

    private void swap(int i, int j) {
        int tmp = heapArray[i];
        heapArray[i] = heapArray[j];
        heapArray[j] = tmp;
    }

    private void percolateUp(int i) {
        int parent = i / 2;
        if (parent > 0 && heapArray[i] > heapArray[parent]) {
            swap(i, parent);
            i = parent;
            percolateUp(i);
        }
    }

    private void percolateDown(int i) {
        int largest = i;
        int left = i * 2;
        int right = i * 2 + 1;

        if (left <= cur && heapArray[left] > heapArray[largest]) {
            largest = left;
        }

        if (right <= cur && heapArray[right] > heapArray[largest]) {
            largest = right;
        }

        if (largest != i) {
            swap(i, largest);
            percolateDown(largest);
        }
    }

    public int findKthLargest(int[] nums, int k) {
        KthLargestElement215 heap = new KthLargestElement215(nums.length);
        for (int num : nums) {
            heap.insert(num);
        }

        for (int i = 0; i < k -1; i++) {
            heap.extract();
        }

        return heap.extract();
    }
}