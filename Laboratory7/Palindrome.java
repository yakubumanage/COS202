/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 7
 * Task 7.7: Palindrome Numbers
 * Description: This program checks whether an integer
 * is a palindrome and displays all three-digit
 * palindrome numbers between 100 and 999.
 */
package Laboratory7;

public class Palindrome {

    public static boolean isPalindrome(int n) {

        int original = n;
        int reversed = 0;

        while (n > 0) {

            int digit = n % 10;

            reversed = reversed * 10 + digit;

            n = n / 10;
        }

        return original == reversed;
    }

    public static void main(String[] args) {

        System.out.println("Palindromic numbers from 100 to 999:");

        for (int i = 100; i <= 999; i++) {

            if (isPalindrome(i)) {
                System.out.println(i);
            }
        }
    }
}