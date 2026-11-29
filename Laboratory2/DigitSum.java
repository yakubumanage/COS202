/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 2
 * Task 2.7: Sum of Three-Digit Number
 * Description: This program accepts a three-digit
 * integer and calculates the sum of its digits
 * without using a loop.
 */
public class DigitSum {
    public static void main(String[] args) {
        //three-digits integer
        int number = 472;
        //Extracting the hundeds digits
        int hundreds = number / 100;
        // Extracting the tens digits
        int tens = (number / 10 ) % 10;
        //Extracting the units digits
        int units = number % 10;
        //Adding the Digits
        int sum = hundreds + tens + units;
        //output
        System.out.println("Hundreds: " + hundreds);
        System.out.println("Tens: " + tens);
        System.out.println("Units: " + units);

        System.out.println("Sum of Digits: " + sum);
    }
}

