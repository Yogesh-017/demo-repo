import java.util.Scanner;

public class ArmstrongNumber {
    public static boolean arm(int n) {
        if (n == 0) {
            return true;
        }
        int temp = n;
        int count = 0;
        while (temp != 0) {

            temp = temp / 10;
            count++;
        }
        // System.out.println(count);
        temp = n;
        int sum = 0;
        while (temp != 0) {

            int lastdigit = temp % 10;
            temp = temp / 10;
            sum += Math.pow(lastdigit, count);
            // System.out.println(temp + " " + sum);
        }

        return sum == n;
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        System.out.println(arm(n));
        sc.close();
    }
}
