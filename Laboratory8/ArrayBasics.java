/*YAKUBU TIMOTHY SOLOMON
CIS/CSS/24/006
CYBER SECURITY*/
/*
 * Laboratory 8
 * Task 8.1: Basic Array Operations
 * Description: This program accepts ten integers
 * and calculates their sum, average, maximum,
 * minimum and the number of values above average.
 */
package Laboratory8;

import java.util.Scanner;

public class ArrayBasics {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10];

        int sum = 0;
        int maximum;
        int minimum;

        System.out.println("Enter 10 integers:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();

            sum += numbers[i];
        }

        maximum = numbers[0];
        minimum = numbers[0];

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > maximum) {
                maximum = numbers[i];
            }

            if (numbers[i] < minimum) {
                minimum = numbers[i];
            }
        }

        double average = (double) sum / numbers.length;

        int aboveAverage = 0;

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > average) {
                aboveAverage++;
            }
        }

        System.out.println("\nSum: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Maximum: " + maximum);
        System.out.println("Minimum: " + minimum);
        System.out.println("Values above average: " + aboveAverage);

        input.close();
    }
}