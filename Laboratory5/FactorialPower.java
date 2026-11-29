/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 5
 * Task 5.3: Factorial and Power Calculation
 * Description: This program calculates the factorial
 * of a number and the power of 2 using loops.
 */
package Laboratory5;

import java.util.Scanner;

public class FactorialPower {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number (0 to 20): ");
        int n = input.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Please enter a number between 0 and 20.");
        } else {

            long factorial = 1;
            long power = 1;

            // Calculate factorial
            for (int i = 1; i <= n; i++) {
                factorial *= i;
            }

            // Calculate 2 raised to power n
            for (int i = 1; i <= n; i++) {
                power *= 2;
            }

            System.out.println(n + "! = " + factorial);
            System.out.println("2^" + n + " = " + power);
        }
        
        input.close();
    }
}