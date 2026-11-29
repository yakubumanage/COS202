/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 7
 * Task 7.5: Testing Mathematical Utility Methods
 * Description: This program tests the methods
 * defined in the MathUtil class using different values.
 */
package Laboratory7;

public class MathUtilTest {

    public static void main(String[] args) {

        System.out.println("TESTING PRIME NUMBERS");

        System.out.println(MathUtil.isPrime(2));
        System.out.println(MathUtil.isPrime(7));
        System.out.println(MathUtil.isPrime(10));
        System.out.println(MathUtil.isPrime(13));


        System.out.println("\nTESTING FACTORIAL");

        System.out.println(MathUtil.factorial(3));
        System.out.println(MathUtil.factorial(4));
        System.out.println(MathUtil.factorial(5));
        System.out.println(MathUtil.factorial(6));


        System.out.println("\nTESTING GCD");

        System.out.println(MathUtil.gcd(12, 8));
        System.out.println(MathUtil.gcd(20, 10));
        System.out.println(MathUtil.gcd(15, 5));
        System.out.println(MathUtil.gcd(24, 18));


        System.out.println("\nTESTING POWER");

        System.out.println(MathUtil.power(2, 3));
        System.out.println(MathUtil.power(3, 2));
        System.out.println(MathUtil.power(4, 2));
        System.out.println(MathUtil.power(5, 3));
    }
}