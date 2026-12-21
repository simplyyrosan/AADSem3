package lab3;

public class Q4 {
    public static void main(String[] args) {

        int[] arr = {5, 1, 1, 1, 2, 3, 5};
        int n = arr.length;
        int iteration = 1;

        while (true) {

            // Find the smallest positive element
            int smallest = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (arr[i] > 0 && arr[i] < smallest) {
                    smallest = arr[i];
                }
            }

            // If no positive element is left, stop
            if (smallest == Integer.MAX_VALUE) {
                break;
            }

            // Subtract the smallest value from every element
            for (int i = 0; i < n; i++) {
                arr[i] = arr[i] - smallest;

                // Avoid negative values
                if (arr[i] < 0) {
                    arr[i] = 0;
                }
            }

            // Count non-zero elements
            int count = 0;
            for (int i = 0; i < n; i++) {
                if (arr[i] > 0) {
                    count++;
                }
            }

            System.out.print("After Iteration " + iteration + " : " + count + " corresponds to [");

            // Print remaining non-zero elements
            for (int i = 0; i < n; i++) {
                if (arr[i] > 0) {
                    System.out.print(arr[i] + " ");
                }
            }

            System.out.println("] after subtraction");

            iteration++;
        }
    }
}