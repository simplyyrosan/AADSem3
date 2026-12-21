package lab3;

public class Q7 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Original array: " + java.util.Arrays.toString(arr));
        rotate(arr, 2);
        System.out.println("Array after rotation: " + java.util.Arrays.toString(arr));
    }
    public static void rotate(int[] arr, int d) {
        int n = arr.length;
        d = d % n; // Handle cases where d > n
        reverse(arr, 0, d - 1);
        reverse(arr, d, n - 1);
        reverse(arr, 0, n - 1);
    }
    public static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}

