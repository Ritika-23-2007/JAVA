package recursions;

import java.util.Scanner;

public class FunctionCallingItself {
    public static void main(String[] args) {
        System.out.println("Function Calling Itself.\nEnter a number:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        print(n);
        sc.close();
    }

    public static void print(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        print(n - 1);
    }
}
