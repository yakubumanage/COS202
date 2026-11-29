/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 3
 * Task 3.2: Average of Test Scores
 * Description: This program accepts three test scores
 * as double values, calculates their average
 * and displays the result to one decimal place.
 */
package Laboratory3;
import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter first score: ");
        double score1 = input.nextDouble();

        System.out.println("Enter second score");
        double score2 = input.nextDouble();

        System.out.println("Enter third score");
        double score3 =  input.nextDouble();

        double average = (score1 + score2 + score3) / 3;

        System.out.printf("Average : %.1f5n", average);
        input.close();
    }
}
