package lab5;

import java.util.Arrays;

public class Q6 {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        Arrays.sort(a);

        int count = 0;

        for (int i = 0; i < a.length - 2; i++)
            for (int j = i + 1; j < a.length - 1; j++)
                for (int k = j + 1; k < a.length && a[i] + a[j] > a[k]; k++)
                    count++;

        System.out.println(count);
    }
}