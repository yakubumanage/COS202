/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 5
 * Task 5.2: Sum, Average, Highest and Lowest Marks
 * Description: This program accepts students' marks
 * until -1 is entered, then calculates the total,
 * average, highest mark, lowest mark and number of marks.
 */
package Laboratory5;

import java.util.Scanner;

public class SumAverage {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int count = 0;
        double sum = 0;
        double highest = Double.NEGATIVE_INFINITY;
        double lowest = Double.POSITIVE_INFINITY;

        System.out.println("Enter marks (-1 to stop):");

        while (true) {
            System.out.print("Enter mark: ");
            double mark = input.nextDouble();

            if (mark == -1) {
                break;
            }

            sum += mark;
            count++;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
        }

        System.out.println("\nResults:");

        if (count > 0) {
            System.out.println("Number of marks: " + count);
            System.out.println("Sum: " + sum);
            System.out.println("Average: " + (sum / count));
            System.out.println("Highest mark: " + highest);
            System.out.println("Lowest mark: " + lowest);
        } else {
            System.out.println("No marks were entered.");
        }

        input.close();
    }
}