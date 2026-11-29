/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 9
 * Task 9.6: Email Validation
 * Description: This program checks whether an email
 * address meets basic validation rules, including
 * the presence of exactly one @ symbol, a dot after it
 * and the absence of spaces.
 */
package Laboratory9;

import java.util.Scanner;

public class EmailCheck {

    public static boolean isValidEmail(String email) {

        if (email.contains(" ")) {
            return false;
        }

        int atPosition = email.indexOf('@');

        if (atPosition <= 0) {
            return false;
        }

        if (atPosition != email.lastIndexOf('@')) {
            return false;
        }

        int dotPosition = email.indexOf('.', atPosition + 1);

        if (dotPosition <= atPosition + 1) {
            return false;
        }

        if (dotPosition == email.length() - 1) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter your email address: ");

        String email = input.nextLine();

        if (isValidEmail(email)) {

            System.out.println("Valid email address.");

        } else {

            System.out.println("Invalid email address.");
        }

        input.close();
    }
}