import java.util.Scanner;

public class CountDigits {

    public static int count(int n) {
        int counter = 0;
        int a = n;
        while (a != 0) {
            // a = n % 10; <-- This was causing your infinite loop!
            a = a / 10; // We divide by 10 to chop off the last digit.
            counter++;
        }
        return counter;

    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(count(n));
        sc.close();
    }
}