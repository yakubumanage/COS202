/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 9
 * Task 9.2: String Comparison
 * Description: This program compares two words
 * using equals(), equalsIgnoreCase() and compareToIgnoreCase()
 * to determine whether they are equal and their alphabetic order.
 */
package Laboratory9;

import java.util.Scanner;

public class StringComparison {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String word1 = input.nextLine();

        System.out.print("Enter second word: ");
        String word2 = input.nextLine();

        System.out.println("Are they equal? " + word1.equals(word2));

        System.out.println("Equal ignoring case? "
                + word1.equalsIgnoreCase(word2));

        int result = word1.compareToIgnoreCase(word2);

        if (result < 0) {

            System.out.println(word1 + " comes first alphabetically.");

        } else if (result > 0) {

            System.out.println(word2 + " comes first alphabetically.");

        } else {

            System.out.println("Both words are alphabetically equal.");
        }

        input.close();
    }
}