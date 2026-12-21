package lab6;

public class Q4 {
    private static void minHeapify(int[] array, int heapSize, int index) {
        while (true) {
            int smallest = index;
            int leftChild = 2 * index + 1;
            int rightChild = leftChild + 1;

            if (leftChild < heapSize && array[leftChild] < array[smallest]) {
                smallest = leftChild;
            }
            if (rightChild < heapSize && array[rightChild] < array[smallest]) {
                smallest = rightChild;
            }
            if (smallest == index) {
                return;
            }

            int temporary = array[index];
            array[index] = array[smallest];
            array[smallest] = temporary;
            index = smallest;
        }
    }

    public static void heapSortDescending(int[] array) {
        for (int index = array.length / 2 - 1; index >= 0; index--) {
            minHeapify(array, array.length, index);
        }

        for (int heapSize = array.length - 1; heapSize > 0; heapSize--) {
            int temporary = array[0];
            array[0] = array[heapSize];
            array[heapSize] = temporary;
            minHeapify(array, heapSize, 0);
        }
    }

    private static void printArray(int[] array) {
        for (int index = 0; index < array.length; index++) {
            if (index > 0) {
                System.out.print(" ");
            }
            System.out.print(array[index]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] array = {8, 5, 7, 4, 1, 6, 3, 2};

        heapSortDescending(array);
        printArray(array);
    }
}
