import java.util.Scanner;

public class PalindromeNumber {

    public static boolean isPalindrome(int x) {
        // Edge Case 1: Negative numbers are NEVER palindromes. (e.g., -121 reversed is
        // 121-)
        if (x < 0) {
            return false;
        }

        int originalNumber = x;
        int reversedNumber = 0;

        // STEP 1: Reverse the number using the exact logic we discussed earlier!
        // Hint: use a while loop, extract the last digit, append it to reversedNumber,
        // chop x.

        while (x != 0) {
            int lastDigit = x % 10; // 1. Extract last digit
            reversedNumber = (reversedNumber * 10) + lastDigit; // 2. Append it
            x = x / 10; // 3. Chop original number
        }

        // STEP 2: If the reversedNumber matches the originalNumber, it's a palindrome!
        return originalNumber == reversedNumber;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to check for palindrome: ");
        int n = sc.nextInt();

        if (isPalindrome(n)) {
            System.out.println(n + " is a Palindrome!");
        } else {
            System.out.println(n + " is NOT a Palindrome.");
        }

        sc.close();
    }
}
