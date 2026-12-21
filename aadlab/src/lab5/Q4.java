package lab5;

public class Q4 {
    public static void main(String[] args) {
        int[] a = {3, 4, 8, 1, 2, 16, 15, 7, 11};
        int k = 18;

        for (int i = 0; i < a.length - 2; i++)
            for (int j = i + 1; j < a.length - 1; j++)
                for (int l = j + 1; l < a.length; l++)
                    if (a[i] + a[j] + a[l] == k) {
                        System.out.println("YES");
                        return;
                    }

        System.out.println("NO");
    }
}