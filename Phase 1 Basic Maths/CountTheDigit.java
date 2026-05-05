import java.util.Scanner;

public class CountTheDigit {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int z = n;
        int count = 0;
        while (n != 0) {

            int a = n % 10;
            n = n / 10; // MUST chop BEFORE continue, otherwise infinite loop!
            if (a == 0) {
                continue;
            }
            if (z % a == 0) {
                count++;
            }

        }
        System.out.println(count);
        sc.close();
    }
}