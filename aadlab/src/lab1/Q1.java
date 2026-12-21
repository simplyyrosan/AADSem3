package lab1;
import java.util.*;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Sum of digits from 1 to " + n + " is: " + sumOfDigits(n, 0));   
        System.out.println("Sum of digits from 1 to " + n + " is: " + sum(n));


    }

    public static int sumOfDigits(int n, int sum) {
 
        if (n==0) {
            return sum;
        }
        return sumOfDigits(n-1, sum+n);
    }

    public static int sum(int n) {
        if (n == 0) {
            return 0;
        }

        return n + sum(n - 1);

    }
}
