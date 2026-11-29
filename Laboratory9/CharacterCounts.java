/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 9
 * Task 9.3: Character Counting
 * Description: This program examines a string
 * and counts the number of vowels, consonants,
 * digits and spaces.
 */
package Laboratory9;

import java.util.Scanner;

public class CharacterCounts {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a line of text: ");
        String text = input.nextLine();

        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;

        for (int i = 0; i < text.length(); i++) {

            char ch = Character.toLowerCase(text.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {

                vowels++;

            } else if (ch >= 'a' && ch <= 'z') {

                consonants++;

            } else if (ch >= '0' && ch <= '9') {

                digits++;

            } else if (ch == ' ') {

                spaces++;
            }
        }

        System.out.println("Vowels: " + vowels);

        System.out.println("Consonants: " + consonants);

        System.out.println("Digits: " + digits);

        System.out.println("Spaces: " + spaces);

        input.close();
    }
}