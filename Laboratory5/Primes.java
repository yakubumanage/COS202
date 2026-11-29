/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 5
 * Task 5.6: Prime Numbers
 * Description: This program identifies and displays
 * all prime numbers between 1 and 100.
 */
package Laboratory5;

public class Primes {
    public static void main(String[] args) {

        System.out.println("Prime numbers between 1 and 100:");

        for (int number = 2; number <= 100; number++) {

            boolean isPrime = true;

            for (int i = 2; i <= number / i; i++) {
                if (number % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(number + " ");
            }
        }

        System.out.println();
    }
}