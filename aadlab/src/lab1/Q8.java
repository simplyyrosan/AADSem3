package lab1;

public class Q8 {
    public static void main(String[] args) {
        int[] arr = {1, 4, 5, 7};
        int n = 0;
        for (int i = 0; i < arr[arr.length-1]; i++) {
            if (i != arr[n] - 1) {
                System.out.println("Missing number is: " + (i + 1));
            } else {
                n++;
            }
        }
    }
}
