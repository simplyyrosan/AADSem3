package lab6;


public class Q3 {

    // Function to maintain Max Heap
    static void heapify(int[] arr, int n, int i) {

        int largest = i;

        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {

            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    // Function to find kth largest element
    static int kthLargest(int[] arr, int k) {

        int n = arr.length;

        if (k < 1 || k > n) {
            return -1;
        }

        // Step 1: Create Max Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Step 2: Delete root k times
        int size = n;

        for (int i = 1; i <= k; i++) {

            int largest = arr[0];

            arr[0] = arr[size - 1];

            size--;

            heapify(arr, size, 0);

            // Step 3: Return kth deleted element
            if (i == k) {
                return largest;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {10, 5, 20, 8, 15, 30, 25};

        int k = 3;

        System.out.println(
            "Kth Largest Element: " +
            kthLargest(arr, k)
        );
    }
}
