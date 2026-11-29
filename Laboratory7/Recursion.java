/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 7
 * Task 7.6: Recursion
 * Description: This program demonstrates recursion
 * by calculating the sum of the first n natural numbers,
 * calculating powers and reversing a string.
 */
package Laboratory7;

public class Recursion {

    // Sum of first n integers
    public static int sum(int n) {

        if (n == 0) {
            return 0;
        }

        return n + sum(n - 1);
    }

    // Power of a number
    public static int power(int base, int exponent) {

        if (exponent == 0) {
            return 1;
        }

        return base * power(base, exponent - 1);
    }

    // Reverse a string
    public static String reverse(String text) {

        if (text.length() <= 1) {
            return text;
        }

        return reverse(text.substring(1)) + text.charAt(0);
    }

    public static void main(String[] args) {

        System.out.println("Sum of first 5 integers: " + sum(5));

        System.out.println("2 raised to power 3: " + power(2, 3));

        System.out.println("Reverse of Java: " + reverse("Java"));
    }
}