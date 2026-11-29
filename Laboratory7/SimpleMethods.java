/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 7
 * Task 7.1: Simple Methods
 * Description: This program demonstrates methods
 * for calculating the cube of a number, checking
 * odd numbers and finding the maximum of three numbers.
 */
package Laboratory7;

public class SimpleMethods {

    public static int cube(int n) {
        return n * n * n;
    }

    public static boolean isOdd(int n) {
        return n % 2 != 0;
    }

    public static int maxOfThree(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {

        System.out.println("Cube of 3: " + cube(3));

        System.out.println("Is 7 odd? " + isOdd(7));

        System.out.println("Largest number: " + maxOfThree(10, 25, 15));
    }
}