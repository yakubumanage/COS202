/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 9
 * Task 9.8: Letter Frequency
 * Description: This program analyses a paragraph
 * and counts the frequency of each letter
 * of the English alphabet using an integer array.
 */
package Laboratory9;

import java.util.Scanner;

public class LetterFrequency {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] frequency = new int[26];

        System.out.println("Enter a paragraph:");

        String paragraph = input.nextLine();

        for (int i = 0; i < paragraph.length(); i++) {

            char ch = Character.toLowerCase(paragraph.charAt(i));

            if (ch >= 'a' && ch <= 'z') {

                frequency[ch - 'a']++;
            }
        }

        System.out.println("\nLETTER FREQUENCY TABLE");

        for (int i = 0; i < 26; i++) {

            char letter = (char) ('a' + i);

            System.out.println(letter + " : " + frequency[i]);
        }

        input.close();
    }
}