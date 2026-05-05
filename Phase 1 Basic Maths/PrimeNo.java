import java.util.Scanner;

public class PrimeNo {

    public static boolean Prime(int n) {
        // 1. Edge case: 0 and 1 are NOT prime numbers.
        if (n <= 1) {
            return false;
        }

        // 2. The loop: Check numbers from 2 up to the square root of n.
        // Math trick: checking (i * i <= n) is the exact same as (i <= Math.sqrt(n))!
        for (int i = 2; i * i <= n; i++) {
            // 3. If 'n' is evenly divisible by 'i', it's NOT a prime number.
            // Write your if condition here using the modulo % operator!
            if (n % i == 0) {
                return false; // 🚨 If we find a divisor, it is NOT prime!
            }
        }

        // 4. If we survive the entire loop without finding any divisors, it IS prime!
        return true;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(Prime(n));
        sc.close();
    }
}
