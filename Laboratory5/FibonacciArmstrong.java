/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 5
 * Task 5.8: Fibonacci and Armstrong Numbers
 * Description: This program displays the first 20
 * Fibonacci numbers and identifies Armstrong numbers
 * between 100 and 999.
 */
package Laboratory5;

public class FibonacciArmstrong {
    public static void main(String[] args) {

        // First 20 Fibonacci numbers
        System.out.println("First 20 Fibonacci Numbers:");

        int first = 0;
        int second = 1;

        for (int i = 1; i <= 20; i++) {

            System.out.print(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }

        System.out.println("\n");

        // Armstrong numbers between 100 and 999
        System.out.println("Armstrong Numbers between 100 and 999:");

        for (int number = 100; number <= 999; number++) {

            int original = number;
            int sum = 0;

            while (original > 0) {

                int digit = original % 10;
                sum += digit * digit * digit;
                original /= 10;
            }

            if (sum == number) {
                System.out.print(number + " ");
            }
        }

        System.out.println();
    }
}