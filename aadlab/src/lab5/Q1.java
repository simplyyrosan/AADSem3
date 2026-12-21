package lab5;

public class Q1 {
    public static void main(String[] args) {
        System.out.println("Checking if the array is sorted in ascending order:");
        int[] a = {12, 23, 45, 32, 56, 78};

        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] > a[i + 1]) {
                System.out.println("No");
                return;
            }
        }
        System.out.println("Yes");
    }

    
}
