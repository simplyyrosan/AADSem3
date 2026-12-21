package lab3;

public class Q5 {

    public static void main(String[] args) {
        int[] values = {5, 1, 1, 1, 2, 3, 5};
        reduce(values);
    }

    public static void reduce(int[] values) {

        if (values.length == 0) {
            return;
        }
        int small = values[0];
        for (int j : values) {
            if (j < small) {
                small = j;
            }
        }

        for (int j=0; j < values.length; j++) {
            values[j] -= small;
            if (values[j] != 0) {
                System.out.print(values[j] + " ");
            }
        }
        System.out.println();
        reduce(values);
        
    }
}
    

