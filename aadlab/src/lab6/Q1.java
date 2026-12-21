package lab6;

public class Q1 {
    public static boolean isMinPriorityQueue(int[] arr) {
        for (int parent = 0; parent < arr.length / 2; parent++) {
            int leftChild = 2 * parent + 1;
            int rightChild = leftChild + 1;

            if (arr[parent] > arr[leftChild]
                    || (rightChild < arr.length && arr[parent] > arr[rightChild])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 3, 2, 7, 4, 6, 5, 8};
        int[] arr2 = {1, 3, 4, 7, 2, 5, 6, 8};

        System.out.println(isMinPriorityQueue(arr1) ? "YES" : "NO");
        System.out.println(isMinPriorityQueue(arr2) ? "YES" : "NO");
    }
}
