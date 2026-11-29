/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 3
 * Task 3.3: Newline Trap
 * Description: This program demonstrates the newline
 * problem that occurs when using nextInt() followed
 * by nextLine(). It also shows how to correct the problem.
 */
package Laboratory3;
import java.util.Scanner;

public class NewLineTrap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = input.nextInt();
        input.nextLine();

        System.out.print("Enter your full name: ");
        String name = input.nextLine();

        System.out.println("Age: " + age);
        System.out.println("Name: " + name);

        input.close();
    }
}
