package lab1;
import java.util.*;

//Q6 write a program which takes an intger in decimal form as input and prints its hexadecimal representation using recursion. Hint use array.
public class Q6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int decimal = sc.nextInt();
        System.out.println("Hexadecimal of " + decimal + " is: " + toHex(decimal));
    }

    public static String toHex(int n) {
        if (n == 0) {
            return "";
        }
        int remainder = n % 16;
        char hexChar;
        if (remainder < 10) {
            hexChar = (char) ('0' + remainder);
        } else {
            hexChar = (char) ('A' + (remainder - 10));
        }
        return toHex(n / 16) + hexChar;
    }
}