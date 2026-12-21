package lab6;

public class Q2 {
    /*
     * MAX-HEAP-INCREASE-KEY(heap, index, newKey)
     * 1. Set heap[index] to newKey.
     * 2. While the key is greater than its parent, exchange the two keys.
     * 3. Continue until the max-heap property is restored.
     */
    public static void increaseKey(int[] heap, int index, int newKey) {
        if (index < 0 || index >= heap.length) {
            throw new IllegalArgumentException("Invalid element index");
        }
        if (newKey < heap[index]) {
            throw new IllegalArgumentException("New key must not be smaller than the current key");
        }

        heap[index] = newKey;

        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap[parent] >= heap[index]) {
                break;
            }

            int temporary = heap[parent];
            heap[parent] = heap[index];
            heap[index] = temporary;
            index = parent;
        }
    }

    public static void printHeap(int[] heap) {
        for (int i = 0; i < heap.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(heap[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] heap = {8, 5, 7, 4, 1, 6, 3, 2};
        int index = 4;
        int newKey = 10;

        System.out.print("Before: ");
        printHeap(heap);
        increaseKey(heap, index, newKey);
        System.out.print("After:  ");
        printHeap(heap);
    }
}
