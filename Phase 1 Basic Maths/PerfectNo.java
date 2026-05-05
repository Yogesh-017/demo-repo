import java.util.Scanner;

public class PerfectNo {
    public static boolean Perfect(int n) {

        int sum = 0;
        if (n <= 1) {
            return false;
        }
        for (int i = 1; i * i <= n; i++) {

            if (n % i == 0) {
                sum += i;
                if (n / i != i) {
                    sum += (n / i);
                }
            }
        }
        return (sum - n) == n;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(Perfect(n));
        sc.close();

    }
}
