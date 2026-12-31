package recursions;
import java.util.Scanner;
public class AtoPowerB {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter base number (A):");
        int a = sc.nextInt();
        System.out.println("Enter exponent (B):");
        int b = sc.nextInt();
        if (b < 0) {
            System.out.println("Exponent should be a non-negative integer.");
            sc.close();
            return;
        }
        int result = power(a, b);
        System.out.println(a + " raised to the power of " + b + " is: " + result);
        sc.close();
    }
    public static int power(int a, int b) {
        if(b == 0) {
            return 1;
        }
        return a * power(a, b - 1);
    }
}
