package lab1;
//find the missing number in an array of size n-1 containing numbers from 1 to n
public class Q7 {
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 8};
        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i+1] != arr[i] + 1) {
                System.out.println("Missing number is: " + (arr[i] + 1));
            }
        }

    }
}
