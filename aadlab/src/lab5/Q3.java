package lab5;

import java.util.Arrays;

public class Q3 {
    public static void main(String[] args) {
        int[] a = {1, 7, 5, 4, 1, 22, 9, 7, 22, 4, 9, 18, 4};
        int k = 5;

        Arrays.sort(a);
        System.out.println(a[k - 1]);
    }
}