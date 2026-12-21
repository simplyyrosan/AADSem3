package lab5;

public class Q2 {
    public static void main(String[] args) {
        int value = 4;
        int[] x = {1, 5, 4, 3, 7};
        int[] y = {2, 9, 6, 7, 8};

        for (int i = 0; i < x.length; i++)
            for (int j = 0; j < y.length; j++)
                if (Math.abs(x[i] - y[j]) == value)
                    System.out.print("(" + x[i] + "," + y[j] + ") ");
    }
}
