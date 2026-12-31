package recursions;
import java.util.Scanner;
public class Facrorial {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
            sc.close();
            return;
        }
        int result = factorial(n);
        System.out.println("Factorial of " + n + " is: " + result);
        sc.close();
    }
    public static int factorial(int n) {
        if (n == 1 || n == 0) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}
