import java.util.Scanner;

public class PrintDivisors {
    public static void printAllDivisors(int n) {
        int sum = 0;
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                sum += i;
                System.out.print(i + " ");
                if (n / i != i) {
                    System.out.print((n / i) + " ");
                    sum += (n / i);
                }
            }
        }
        System.out.println(sum);
        System.out.println();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to find its divisors: ");
        int n = sc.nextInt();
        printAllDivisors(n);
        sc.close();
    }
}
