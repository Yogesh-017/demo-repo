import java.util.Scanner;

public class GCD {
    public static int Gcd(int a, int b) {
        int rem = a;
        while (a != 0) {

            rem = a % b;

            if (rem == 0) {

                break;
            }
            a = b;
            b = rem;
        }
        return b;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println(Gcd(a, b));
        sc.close();
    }
}
