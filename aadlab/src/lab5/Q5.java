package lab5;

public class Q5 {
    public static void main(String[] args) {
        int[] a = {4, 8, 1, 2, 16, 15};
        int sum = 0;

        for (int x : a) sum += x;

        for (int i = 0; i < a.length - 1; i++)
            for (int j = i + 1; j < a.length; j++)
                if (2 * (a[i] + a[j]) == sum) {
                    System.out.println(a[i] + ", " + a[j]);
                    return;
                }

        System.out.println("No pair");
    }
}