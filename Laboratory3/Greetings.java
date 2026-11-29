/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 3
 * Task 3.1: Greeting Program
 * Description: This program asks the user to enter
 * their first name and last name, then displays
 * a welcome message in the format Last Name, First Name.
 */
package Laboratory3;
import java.util.Scanner;

public class Greetings {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter your first name: ");
        String firstName = input.nextLine();

        System.out.println("Enter your last name: ");
        String lastName = input.nextLine();

        System.out.println("Welcome, " + lastName +"," + firstName);

        input.close();
    }
}
