/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 7
 * Task 7.5: Mathematical Utility Class
 * Description: This program provides utility methods
 * for checking prime numbers, calculating factorials,
 * finding the greatest common divisor and calculating powers.
 */
package Laboratory7;

public class MathUtil {

    public static boolean isPrime(int n) {

        if (n <= 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {

            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static long factorial(int n) {

        if (n < 0) {
            throw new IllegalArgumentException("Negative number not allowed");
        }

        long result = 1;

        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    public static int gcd(int a, int b) {

        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {

            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static long power(int base, int exponent) {

        if (exponent < 0) {
            throw new IllegalArgumentException("Negative exponent not allowed");
        }

        long result = 1;

        for (int i = 1; i <= exponent; i++) {
            result *= base;
        }

        return result;
    }
}