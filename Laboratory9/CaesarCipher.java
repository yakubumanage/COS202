/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 9
 * Task 9.7: Caesar Cipher
 * Description: This program encrypts and decrypts
 * messages using the Caesar cipher technique
 * with a user-specified shift value.
 */
package Laboratory9;

import java.util.Scanner;

public class CaesarCipher {

    public static String encrypt(String message, int shift) {

        String result = "";

        shift = ((shift % 26) + 26) % 26;

        for (int i = 0; i < message.length(); i++) {

            char ch = message.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {

                ch = (char) ('A' + (ch - 'A' + shift) % 26);

            } else if (ch >= 'a' && ch <= 'z') {

                ch = (char) ('a' + (ch - 'a' + shift) % 26);
            }

            result += ch;
        }

        return result;
    }

    public static String decrypt(String message, int shift) {

        return encrypt(message, -shift);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a message: ");
        String message = input.nextLine();

        System.out.print("Enter shift value: ");
        int shift = input.nextInt();

        String encrypted = encrypt(message, shift);

        String decrypted = decrypt(encrypted, shift);

        System.out.println("Original message: " + message);

        System.out.println("Encrypted message: " + encrypted);

        System.out.println("Decrypted message: " + decrypted);

        input.close();
    }
}